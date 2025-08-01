package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FgActGeBytearray;
import com.bsit.codegeneration.mapper.FgActGeBytearrayMapper;
import com.bsit.codegeneration.record.FgActReDeployment;
import com.bsit.codegeneration.mapper.FgActGeBytearrayWithFgActReDeploymentMapper;
import com.bsit.codegeneration.record.FgActRuExtTask;
import com.bsit.codegeneration.mapper.FgActGeBytearrayWithFgActRuExtTaskMapper;
import com.bsit.codegeneration.record.FgActRuJob;
import com.bsit.codegeneration.mapper.FgActGeBytearrayWithFgActRuJobMapper;
import com.bsit.codegeneration.record.FgActRuVariable;
import com.bsit.codegeneration.mapper.FgActGeBytearrayWithFgActRuVariableMapper;
import com.bsit.codegeneration.mapper.FgActGeBytearrayWithFgActRuExtTasksMapper;
import com.bsit.codegeneration.mapper.FgActGeBytearrayWithFgActRuJobsMapper;
import com.bsit.codegeneration.mapper.FgActGeBytearrayWithFgActRuVariablesMapper;

@RegisterRowMapper(FgActGeBytearrayMapper.class)
public interface FgActGeBytearrayDao {

    @SqlQuery("SELECT * FROM FG_ACT_GE_BYTEARRAY")
    public List<FgActGeBytearray> findAll();

    @SqlQuery("SELECT * FROM FG_ACT_GE_BYTEARRAY WHERE id = :id")
    public Optional<FgActGeBytearray> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO FG_ACT_GE_BYTEARRAY (ID_, REV_, NAME_, DEPLOYMENT_ID_, BYTES_, GENERATED_, TENANT_ID_, TYPE_, CREATE_TIME_, ROOT_PROC_INST_ID_, REMOVAL_TIME_) VALUES (:ID_, :REV_, :NAME_, :DEPLOYMENT_ID_, :BYTES_, :GENERATED_, :TENANT_ID_, :TYPE_, :CREATE_TIME_, :ROOT_PROC_INST_ID_, :REMOVAL_TIME_)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() FgActGeBytearray entity);

    @SqlUpdate("UPDATE FG_ACT_GE_BYTEARRAY SET ID_ = :ID_, REV_ = :REV_, NAME_ = :NAME_, DEPLOYMENT_ID_ = :DEPLOYMENT_ID_, BYTES_ = :BYTES_, GENERATED_ = :GENERATED_, TENANT_ID_ = :TENANT_ID_, TYPE_ = :TYPE_, CREATE_TIME_ = :CREATE_TIME_, ROOT_PROC_INST_ID_ = :ROOT_PROC_INST_ID_, REMOVAL_TIME_ = :REMOVAL_TIME_ WHERE id = :id")
    public int update(@BindBean() FgActGeBytearray entity);

    @SqlUpdate("DELETE FROM FG_ACT_GE_BYTEARRAY WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_GE_BYTEARRAY f JOIN FG_ACT_RE_DEPLOYMENT f ON f.DEPLOYMENT_ID_ = f.ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActGeBytearrayWithFgActReDeploymentMapper.class)
    public FgActGeBytearray findWithFgActReDeployment(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_GE_BYTEARRAY f LEFT JOIN FG_ACT_RU_EXT_TASK f ON f.ID_ = f.ERROR_DETAILS_ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActGeBytearrayWithFgActRuExtTaskMapper.class)
    public List<FgActRuExtTask> findWithFgActRuExtTask(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_GE_BYTEARRAY f LEFT JOIN FG_ACT_RU_JOB f ON f.ID_ = f.EXCEPTION_STACK_ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActGeBytearrayWithFgActRuJobMapper.class)
    public List<FgActRuJob> findWithFgActRuJob(@Bind("id") Long id);

    @SqlQuery("SELECT f.*, f.* FROM FG_ACT_GE_BYTEARRAY f LEFT JOIN FG_ACT_RU_VARIABLE f ON f.ID_ = f.BYTEARRAY_ID_ WHERE f.id = :id")
    @RegisterRowMapper(FgActGeBytearrayWithFgActRuVariableMapper.class)
    public List<FgActRuVariable> findWithFgActRuVariable(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_EXT_TASK f LEFT JOIN FG_ACT_GE_BYTEARRAY f ON f.ERROR_DETAILS_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActGeBytearrayWithFgActRuExtTasksMapper.class)
    public List<FgActRuExtTask> findFgActRuExtTasks(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_JOB f LEFT JOIN FG_ACT_GE_BYTEARRAY f ON f.EXCEPTION_STACK_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActGeBytearrayWithFgActRuJobsMapper.class)
    public List<FgActRuJob> findFgActRuJobs(@Bind("id") Long id);

    @SqlQuery("SELECT f.* FROM FG_ACT_RU_VARIABLE f LEFT JOIN FG_ACT_GE_BYTEARRAY f ON f.BYTEARRAY_ID_ = f.ID_ WHERE f.ID_ = :id")
    @RegisterRowMapper(FgActGeBytearrayWithFgActRuVariablesMapper.class)
    public List<FgActRuVariable> findFgActRuVariables(@Bind("id") Long id);
}
