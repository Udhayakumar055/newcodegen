package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.BatchStepExecution;
import com.bsit.codegeneration.mapper.BatchStepExecutionMapper;
import com.bsit.codegeneration.record.BatchJobExecution;
import com.bsit.codegeneration.mapper.BatchStepExecutionWithBatchJobExecutionMapper;
import com.bsit.codegeneration.record.BatchStepExecutionContext;
import com.bsit.codegeneration.mapper.BatchStepExecutionWithBatchStepExecutionContextMapper;
import com.bsit.codegeneration.mapper.BatchStepExecutionWithBatchJobExecutionsMapper;
import com.bsit.codegeneration.mapper.BatchStepExecutionWithBatchStepExecutionContextsMapper;

@RegisterRowMapper(BatchStepExecutionMapper.class)
public interface BatchStepExecutionDao {

    @SqlQuery("SELECT * FROM BATCH_STEP_EXECUTION")
    public List<BatchStepExecution> findAll();

    @SqlQuery("SELECT * FROM BATCH_STEP_EXECUTION WHERE id = :id")
    public Optional<BatchStepExecution> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO BATCH_STEP_EXECUTION (STEP_EXECUTION_ID, VERSION, STEP_NAME, JOB_EXECUTION_ID, CREATE_TIME, START_TIME, END_TIME, STATUS, COMMIT_COUNT, READ_COUNT, FILTER_COUNT, WRITE_COUNT, READ_SKIP_COUNT, WRITE_SKIP_COUNT, PROCESS_SKIP_COUNT, ROLLBACK_COUNT, EXIT_CODE, EXIT_MESSAGE, LAST_UPDATED) VALUES (:STEP_EXECUTION_ID, :VERSION, :STEP_NAME, :JOB_EXECUTION_ID, :CREATE_TIME, :START_TIME, :END_TIME, :STATUS, :COMMIT_COUNT, :READ_COUNT, :FILTER_COUNT, :WRITE_COUNT, :READ_SKIP_COUNT, :WRITE_SKIP_COUNT, :PROCESS_SKIP_COUNT, :ROLLBACK_COUNT, :EXIT_CODE, :EXIT_MESSAGE, :LAST_UPDATED)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() BatchStepExecution entity);

    @SqlUpdate("UPDATE BATCH_STEP_EXECUTION SET STEP_EXECUTION_ID = :STEP_EXECUTION_ID, VERSION = :VERSION, STEP_NAME = :STEP_NAME, JOB_EXECUTION_ID = :JOB_EXECUTION_ID, CREATE_TIME = :CREATE_TIME, START_TIME = :START_TIME, END_TIME = :END_TIME, STATUS = :STATUS, COMMIT_COUNT = :COMMIT_COUNT, READ_COUNT = :READ_COUNT, FILTER_COUNT = :FILTER_COUNT, WRITE_COUNT = :WRITE_COUNT, READ_SKIP_COUNT = :READ_SKIP_COUNT, WRITE_SKIP_COUNT = :WRITE_SKIP_COUNT, PROCESS_SKIP_COUNT = :PROCESS_SKIP_COUNT, ROLLBACK_COUNT = :ROLLBACK_COUNT, EXIT_CODE = :EXIT_CODE, EXIT_MESSAGE = :EXIT_MESSAGE, LAST_UPDATED = :LAST_UPDATED WHERE id = :id")
    public int update(@BindBean() BatchStepExecution entity);

    @SqlUpdate("DELETE FROM BATCH_STEP_EXECUTION WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT b.*, b.* FROM BATCH_STEP_EXECUTION b JOIN BATCH_JOB_EXECUTION b ON b.JOB_EXECUTION_ID = b.JOB_EXECUTION_ID WHERE b.id = :id")
    @RegisterRowMapper(BatchStepExecutionWithBatchJobExecutionMapper.class)
    public BatchStepExecution findWithBatchJobExecution(@Bind("id") Long id);

    @SqlQuery("SELECT b.*, b.* FROM BATCH_STEP_EXECUTION b LEFT JOIN BATCH_STEP_EXECUTION_CONTEXT b ON b.STEP_EXECUTION_ID = b.STEP_EXECUTION_ID WHERE b.id = :id")
    @RegisterRowMapper(BatchStepExecutionWithBatchStepExecutionContextMapper.class)
    public List<BatchStepExecutionContext> findWithBatchStepExecutionContext(@Bind("id") Long id);

    @SqlQuery("SELECT b.*, b.* FROM BATCH_STEP_EXECUTION b JOIN BATCH_STEP_EXECUTION_CONTEXT b ON b.id = b.JOB_EXECUTION_ID JOIN BATCH_JOB_EXECUTION b ON b.JOB_EXECUTION_ID = b.JOB_EXECUTION_ID WHERE b.id = :id")
    @RegisterRowMapper(BatchStepExecutionWithBatchJobExecutionsMapper.class)
    public List<BatchJobExecution> findWithBatchJobExecutions(@Bind("id") Long id);

    @SqlQuery("SELECT b.* FROM BATCH_STEP_EXECUTION_CONTEXT b LEFT JOIN BATCH_STEP_EXECUTION b ON b.STEP_EXECUTION_ID = b.STEP_EXECUTION_ID WHERE b.STEP_EXECUTION_ID = :id")
    @RegisterRowMapper(BatchStepExecutionWithBatchStepExecutionContextsMapper.class)
    public List<BatchStepExecutionContext> findBatchStepExecutionContexts(@Bind("id") Long id);
}
