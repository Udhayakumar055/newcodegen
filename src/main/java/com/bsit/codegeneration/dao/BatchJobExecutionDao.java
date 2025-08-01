package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.BatchJobExecution;
import com.bsit.codegeneration.mapper.BatchJobExecutionMapper;
import com.bsit.codegeneration.record.BatchJobInstance;
import com.bsit.codegeneration.mapper.BatchJobExecutionWithBatchJobInstanceMapper;
import com.bsit.codegeneration.record.BatchJobExecutionContext;
import com.bsit.codegeneration.mapper.BatchJobExecutionWithBatchJobExecutionContextMapper;
import com.bsit.codegeneration.record.BatchJobExecutionParams;
import com.bsit.codegeneration.mapper.BatchJobExecutionWithBatchJobExecutionParamsMapper;
import com.bsit.codegeneration.record.BatchStepExecution;
import com.bsit.codegeneration.mapper.BatchJobExecutionWithBatchStepExecutionMapper;
import com.bsit.codegeneration.record.BatchStepExecutionContext;
import com.bsit.codegeneration.mapper.BatchJobExecutionWithBatchStepExecutionContextsMapper;
import com.bsit.codegeneration.mapper.BatchJobExecutionWithBatchStepExecutionsMapper;
import com.bsit.codegeneration.mapper.BatchJobExecutionWithBatchJobExecutionContextsMapper;
import com.bsit.codegeneration.mapper.BatchJobExecutionWithBatchJobExecutionParamssMapper;

@RegisterRowMapper(BatchJobExecutionMapper.class)
public interface BatchJobExecutionDao {

    @SqlQuery("SELECT * FROM BATCH_JOB_EXECUTION")
    public List<BatchJobExecution> findAll();

    @SqlQuery("SELECT * FROM BATCH_JOB_EXECUTION WHERE id = :id")
    public Optional<BatchJobExecution> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO BATCH_JOB_EXECUTION (JOB_EXECUTION_ID, VERSION, JOB_INSTANCE_ID, CREATE_TIME, START_TIME, END_TIME, STATUS, EXIT_CODE, EXIT_MESSAGE, LAST_UPDATED, JOB_CONFIGURATION_LOCATION) VALUES (:JOB_EXECUTION_ID, :VERSION, :JOB_INSTANCE_ID, :CREATE_TIME, :START_TIME, :END_TIME, :STATUS, :EXIT_CODE, :EXIT_MESSAGE, :LAST_UPDATED, :JOB_CONFIGURATION_LOCATION)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() BatchJobExecution entity);

    @SqlUpdate("UPDATE BATCH_JOB_EXECUTION SET JOB_EXECUTION_ID = :JOB_EXECUTION_ID, VERSION = :VERSION, JOB_INSTANCE_ID = :JOB_INSTANCE_ID, CREATE_TIME = :CREATE_TIME, START_TIME = :START_TIME, END_TIME = :END_TIME, STATUS = :STATUS, EXIT_CODE = :EXIT_CODE, EXIT_MESSAGE = :EXIT_MESSAGE, LAST_UPDATED = :LAST_UPDATED, JOB_CONFIGURATION_LOCATION = :JOB_CONFIGURATION_LOCATION WHERE id = :id")
    public int update(@BindBean() BatchJobExecution entity);

    @SqlUpdate("DELETE FROM BATCH_JOB_EXECUTION WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT b.*, b.* FROM BATCH_JOB_EXECUTION b JOIN BATCH_JOB_INSTANCE b ON b.JOB_INSTANCE_ID = b.JOB_INSTANCE_ID WHERE b.id = :id")
    @RegisterRowMapper(BatchJobExecutionWithBatchJobInstanceMapper.class)
    public BatchJobExecution findWithBatchJobInstance(@Bind("id") Long id);

    @SqlQuery("SELECT b.*, b.* FROM BATCH_JOB_EXECUTION b LEFT JOIN BATCH_JOB_EXECUTION_CONTEXT b ON b.JOB_EXECUTION_ID = b.JOB_EXECUTION_ID WHERE b.id = :id")
    @RegisterRowMapper(BatchJobExecutionWithBatchJobExecutionContextMapper.class)
    public List<BatchJobExecutionContext> findWithBatchJobExecutionContext(@Bind("id") Long id);

    @SqlQuery("SELECT b.*, b.* FROM BATCH_JOB_EXECUTION b LEFT JOIN BATCH_JOB_EXECUTION_PARAMS b ON b.JOB_EXECUTION_ID = b.JOB_EXECUTION_ID WHERE b.id = :id")
    @RegisterRowMapper(BatchJobExecutionWithBatchJobExecutionParamsMapper.class)
    public List<BatchJobExecutionParams> findWithBatchJobExecutionParams(@Bind("id") Long id);

    @SqlQuery("SELECT b.*, b.* FROM BATCH_JOB_EXECUTION b LEFT JOIN BATCH_STEP_EXECUTION b ON b.JOB_EXECUTION_ID = b.JOB_EXECUTION_ID WHERE b.id = :id")
    @RegisterRowMapper(BatchJobExecutionWithBatchStepExecutionMapper.class)
    public List<BatchStepExecution> findWithBatchStepExecution(@Bind("id") Long id);

    @SqlQuery("SELECT b.*, b.* FROM BATCH_JOB_EXECUTION b JOIN BATCH_STEP_EXECUTION b ON b.id = b.STEP_EXECUTION_ID JOIN BATCH_STEP_EXECUTION_CONTEXT b ON b.STEP_EXECUTION_ID = b.STEP_EXECUTION_ID WHERE b.id = :id")
    @RegisterRowMapper(BatchJobExecutionWithBatchStepExecutionContextsMapper.class)
    public List<BatchStepExecutionContext> findWithBatchStepExecutionContexts(@Bind("id") Long id);

    @SqlQuery("SELECT b.*, b.* FROM BATCH_JOB_EXECUTION b JOIN BATCH_STEP_EXECUTION_CONTEXT b ON b.id = b.STEP_EXECUTION_ID JOIN BATCH_STEP_EXECUTION b ON b.STEP_EXECUTION_ID = b.STEP_EXECUTION_ID WHERE b.id = :id")
    @RegisterRowMapper(BatchJobExecutionWithBatchStepExecutionsMapper.class)
    public List<BatchStepExecution> findWithBatchStepExecutions(@Bind("id") Long id);

    @SqlQuery("SELECT b.* FROM BATCH_JOB_EXECUTION_CONTEXT b LEFT JOIN BATCH_JOB_EXECUTION b ON b.JOB_EXECUTION_ID = b.JOB_EXECUTION_ID WHERE b.JOB_EXECUTION_ID = :id")
    @RegisterRowMapper(BatchJobExecutionWithBatchJobExecutionContextsMapper.class)
    public List<BatchJobExecutionContext> findBatchJobExecutionContexts(@Bind("id") Long id);

    @SqlQuery("SELECT b.* FROM BATCH_JOB_EXECUTION_PARAMS b LEFT JOIN BATCH_JOB_EXECUTION b ON b.JOB_EXECUTION_ID = b.JOB_EXECUTION_ID WHERE b.JOB_EXECUTION_ID = :id")
    @RegisterRowMapper(BatchJobExecutionWithBatchJobExecutionParamssMapper.class)
    public List<BatchJobExecutionParams> findBatchJobExecutionParamss(@Bind("id") Long id);

    @SqlQuery("SELECT b.* FROM BATCH_STEP_EXECUTION b LEFT JOIN BATCH_JOB_EXECUTION b ON b.JOB_EXECUTION_ID = b.JOB_EXECUTION_ID WHERE b.JOB_EXECUTION_ID = :id")
    @RegisterRowMapper(BatchJobExecutionWithBatchStepExecutionsMapper.class)
    public List<BatchStepExecution> findBatchStepExecutions(@Bind("id") Long id);
}
