package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Category;
import com.bsit.codegeneration.mapper.CategoryMapper;
import com.bsit.codegeneration.record.FilmCategory;
import com.bsit.codegeneration.mapper.CategoryWithFilmCategoryMapper;
import com.bsit.codegeneration.mapper.CategoryWithFilmCategorysMapper;

@RegisterRowMapper(CategoryMapper.class)
public interface CategoryDao {

    @SqlQuery("SELECT * FROM category")
    public List<Category> findAll();

    @SqlQuery("SELECT * FROM category WHERE category_id = :category_id")
    public Optional<Category> findById(@Bind("category_id") String category_id);

    @SqlUpdate("INSERT INTO category (category_id, name, last_update) VALUES (:category_id, :name, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Category entity);

    @SqlUpdate("UPDATE category SET category_id = :category_id, name = :name, last_update = :last_update WHERE category_id = :category_id")
    public int update(@BindBean() Category entity);

    @SqlUpdate("DELETE FROM category WHERE category_id = :category_id")
    public int delete(@Bind("category_id") String category_id);

    @SqlQuery("SELECT c.*, f.* FROM category c LEFT JOIN film_category f ON c.category_id = f.category_id WHERE c.category_id = :category_id")
    @RegisterRowMapper(CategoryWithFilmCategoryMapper.class)
    public List<FilmCategory> findWithFilmCategory(@Bind("category_id") String category_id);

    @SqlQuery("SELECT f.* FROM film_category f LEFT JOIN category c ON f.category_id = c.category_id WHERE f.category_id = :category_id")
    @RegisterRowMapper(CategoryWithFilmCategorysMapper.class)
    public List<FilmCategory> findFilmCategorys(@Bind("category_id") String category_id);
}
