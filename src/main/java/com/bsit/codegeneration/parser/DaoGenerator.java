package com.bsit.codegeneration.parser;

import com.bsit.codegeneration.model.DatabaseConfig;
import com.bsit.codegeneration.model.TargetConfig;
import com.bsit.codegeneration.util.Relationship;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Modifier;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.expr.*;
import java.io.IOException;
import java.nio.file.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class DaoGenerator {

    public static void generateDao(String tableName, ResultSet columns, DatabaseConfig dbConfig, TargetConfig target,
                                  List<Relationship> relationships, List<Relationship> reverseRelationships) throws SQLException, IOException {
        String rawClassName = stripPrefix(tableName, dbConfig.getNamingStrategy().getStripPrefixes());
        String className = toCamelCase(rawClassName, dbConfig.getNamingStrategy().getUppercaseAcronyms(), true);
        String recordClassName = className;
        String daoClassName = className + "Dao";
        String packageName = target.getBasePackage() + "." + target.getDaoPackage();

        CompilationUnit cu = new CompilationUnit();
        cu.setPackageDeclaration(packageName);
        cu.addImport("org.jdbi.v3.sqlobject.statement.SqlQuery");
        cu.addImport("org.jdbi.v3.sqlobject.statement.SqlUpdate");
        cu.addImport("org.jdbi.v3.sqlobject.statement.GetGeneratedKeys");
        cu.addImport("org.jdbi.v3.sqlobject.customizer.Bind");
        cu.addImport("org.jdbi.v3.sqlobject.customizer.BindBean");
        cu.addImport("org.jdbi.v3.sqlobject.config.RegisterRowMapper");
        cu.addImport("java.util.*");
        cu.addImport(target.getBasePackage() + "." + target.getRecordPackage() + "." + recordClassName);
        cu.addImport(target.getBasePackage() + "." + target.getMapperPackage() + "." + className + "Mapper");

        ClassOrInterfaceDeclaration dao = cu.addInterface(daoClassName).addModifier(Modifier.Keyword.PUBLIC);
        dao.addAnnotation(new SingleMemberAnnotationExpr(new Name("RegisterRowMapper"), new NameExpr(className + "Mapper.class")));

        // Collect column names and determine primary key
        String pkField = null;
        String idType = "Long";
        List<String> fieldNames = new ArrayList<>();
        while (columns.next()) {
            String fieldName = columns.getString("COLUMN_NAME");
            fieldNames.add(fieldName);
            if (pkField == null && (fieldName.equalsIgnoreCase("id") || fieldName.endsWith("_id"))) {
                pkField = fieldName;
                idType = mapDbTypeToJava(columns.getString("TYPE_NAME"));
            }
        }
        if (pkField == null) pkField = "id"; // Fallback if no suitable primary key is found

        // Generate basic CRUD methods
        dao.addMember(method("findAll", "List<" + recordClassName + ">",
                "SELECT * FROM " + tableName, Collections.emptyList()));
        dao.addMember(method("findById", "Optional<" + recordClassName + ">",
                "SELECT * FROM " + tableName + " WHERE " + pkField + " = :" + pkField,
                List.of(new Parameter().setType(idType).setName(pkField))));
        dao.addMember(methodWithBean("insert", idType,
                "INSERT INTO " + tableName + " (" + String.join(", ", fieldNames) + ") VALUES (:" + String.join(", :", fieldNames) + ")",
                recordClassName));
        dao.addMember(methodWithBean("update", "int",
                "UPDATE " + tableName + " SET " + String.join(", ", fieldNames.stream().map(f -> f + " = :" + f).toArray(String[]::new)) + " WHERE " + pkField + " = :" + pkField,
                recordClassName));
        dao.addMember(method("delete", "int",
                "DELETE FROM " + tableName + " WHERE " + pkField + " = :" + pkField,
                List.of(new Parameter().setType(idType).setName(pkField)), "Update"));

        // Generate relationship methods
        Set<String> generatedMethods = new HashSet<>();
        for (Relationship rel : relationships) {
            String relatedTable = rel.getRelatedTable();
            String relatedClass = toCamelCase(stripPrefix(relatedTable, dbConfig.getNamingStrategy().getStripPrefixes()), dbConfig.getNamingStrategy().getUppercaseAcronyms(), true);
            cu.addImport(target.getBasePackage() + "." + target.getRecordPackage() + "." + relatedClass);
            cu.addImport(target.getBasePackage() + "." + target.getMapperPackage() + "." + className + "With" + relatedClass + (rel.getType() == Relationship.Type.MANY_TO_MANY ? "s" : "") + "Mapper");

            String methodName = "findWith" + (rel.getType() == Relationship.Type.MANY_TO_MANY ? relatedClass + "s" : relatedClass);
            String returnType = switch (rel.getType()) {
                case ONE_TO_ONE, MANY_TO_ONE -> recordClassName;
                case ONE_TO_MANY, MANY_TO_MANY -> "List<" + relatedClass + ">";
                default -> recordClassName;
            };
            String alias1 = tableName.substring(0, 1).toLowerCase();
            String alias2 = relatedTable.substring(0, 1).toLowerCase();
            String sql = switch (rel.getType()) {
                case ONE_TO_ONE, MANY_TO_ONE ->
                        String.format("SELECT %s.*, %s.* FROM %s %s JOIN %s %s ON %s.%s = %s.%s WHERE %s.%s = :%s",
                                alias1, alias2, tableName, alias1, relatedTable, alias2,
                                alias1, rel.getFkColumn(), alias2, rel.getPkColumn(), alias1, pkField, pkField);
                case ONE_TO_MANY ->
                        String.format("SELECT %s.*, %s.* FROM %s %s LEFT JOIN %s %s ON %s.%s = %s.%s WHERE %s.%s = :%s",
                                alias1, alias2, tableName, alias1, relatedTable, alias2,
                                alias1, rel.getPkColumn(), alias2, rel.getFkColumn(), alias1, pkField, pkField);
                case MANY_TO_MANY -> {
                    String joinTable = rel.getJoinTableName();
                    if (joinTable == null) yield "";
                    String joinAlias = joinTable.substring(0, 1).toLowerCase();
                    yield String.format("SELECT %s.*, %s.* FROM %s %s JOIN %s %s ON %s.%s = %s.%s JOIN %s %s ON %s.%s = %s.%s WHERE %s.%s = :%s",
                            alias1, alias2, tableName, alias1, joinTable, joinAlias,
                            alias1, pkField, joinAlias, rel.getFkColumn(),
                            relatedTable, alias2, joinAlias, rel.getPkColumn(), alias2, rel.getPkColumn(),
                            alias1, pkField, pkField);
                }
                default -> "";
            };

            if (!sql.isEmpty() && generatedMethods.add(methodName)) {
                MethodDeclaration method = method(methodName, returnType, sql, List.of(new Parameter().setType(idType).setName(pkField)));
                method.addAnnotation(new SingleMemberAnnotationExpr(new Name("RegisterRowMapper"), new NameExpr(className + "With" + relatedClass + (rel.getType() == Relationship.Type.MANY_TO_MANY ? "s" : "") + "Mapper.class")));
                dao.addMember(method);
            }
        }

        // Generate reverse relationship methods
        for (Relationship rel : reverseRelationships) {
            String relatedTable = rel.getRelatedTable();
            String relatedClass = toCamelCase(stripPrefix(relatedTable, dbConfig.getNamingStrategy().getStripPrefixes()), dbConfig.getNamingStrategy().getUppercaseAcronyms(), true);
            cu.addImport(target.getBasePackage() + "." + target.getRecordPackage() + "." + relatedClass);
            cu.addImport(target.getBasePackage() + "." + target.getMapperPackage() + "." + className + "With" + relatedClass + "sMapper");

            String methodName = "find" + relatedClass + "s";
            String returnType = "List<" + relatedClass + ">";
            String alias1 = tableName.substring(0, 1).toLowerCase();
            String alias2 = relatedTable.substring(0, 1).toLowerCase();
            String sql = String.format("SELECT %s.* FROM %s %s LEFT JOIN %s %s ON %s.%s = %s.%s WHERE %s.%s = :%s",
                    alias2, relatedTable, alias2, tableName, alias1,
                    alias2, rel.getFkColumn(), alias1, rel.getPkColumn(), alias2, rel.getPkColumn(), pkField);

            if (generatedMethods.add(methodName)) {
                MethodDeclaration method = method(methodName, returnType, sql, List.of(new Parameter().setType(idType).setName(pkField)));
                method.addAnnotation(new SingleMemberAnnotationExpr(new Name("RegisterRowMapper"), new NameExpr(className + "With" + relatedClass + "sMapper.class")));
                dao.addMember(method);
            }
        }

        Path outputPath = Paths.get(target.getOutputDirectory(), packageName.replace(".", "/"), daoClassName + ".java");
        Files.createDirectories(outputPath.getParent());
        Files.writeString(outputPath, cu.toString());
    }

    private static MethodDeclaration method(String name, String returnType, String sql, List<Parameter> params, String annotationType) {
        MethodDeclaration m = new MethodDeclaration();
        m.setName(name).setType(returnType).addModifier(Modifier.Keyword.PUBLIC);
        m.setBody(null);
        m.addAnnotation(new SingleMemberAnnotationExpr(new Name("Sql" + annotationType), new StringLiteralExpr(sql)));
        for (Parameter p : params) {
            p.addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr(p.getNameAsString())));
            m.addParameter(p);
        }
        return m;
    }

    private static MethodDeclaration method(String name, String returnType, String sql, List<Parameter> params) {
        return method(name, returnType, sql, params, "Query");
    }

    private static MethodDeclaration methodWithBean(String name, String returnType, String sql, String beanType) {
        MethodDeclaration m = new MethodDeclaration();
        m.setName(name).setType(returnType).addModifier(Modifier.Keyword.PUBLIC);
        m.setBody(null);
        String annotation = sql.trim().toUpperCase().startsWith("INSERT") || sql.trim().toUpperCase().startsWith("UPDATE") ? "SqlUpdate" : "SqlQuery";
        m.addAnnotation(new SingleMemberAnnotationExpr(new Name(annotation), new StringLiteralExpr(sql)));
        if (annotation.equals("SqlUpdate") && sql.toUpperCase().contains("INSERT")) {
            m.addAnnotation("GetGeneratedKeys");
        }
        Parameter bean = new Parameter().setType(beanType).setName("entity");
        bean.addAnnotation("BindBean");
        m.addParameter(bean);
        return m;
    }

    private static String toCamelCase(String name, List<String> acronyms, boolean capitalizeFirst) {
        String[] parts = name.toLowerCase().split("_+");
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];
            if (part.isEmpty()) continue;
            if (acronyms.contains(part.toUpperCase())) result.append(part.toUpperCase());
            else if (i == 0 && !capitalizeFirst) result.append(part);
            else result.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
        }
        return result.toString();
    }

    private static String stripPrefix(String name, List<String> prefixes) {
        for (String prefix : prefixes) {
            if (name.startsWith(prefix)) return name.substring(prefix.length());
        }
        return name;
    }

    private static String mapDbTypeToJava(String dbType) {
        return switch (dbType.toUpperCase()) {
            case "VARCHAR", "VARCHAR2", "CHAR", "TEXT", "CLOB" -> "String";
            case "NUMBER", "DECIMAL", "NUMERIC", "FLOAT", "INT", "INTEGER" -> "Long";
            case "DATE", "TIMESTAMP" -> "java.time.LocalDateTime";
            default -> "String";
        };
    }
}