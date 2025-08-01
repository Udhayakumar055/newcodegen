package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.BatchStepExecutionContext;
import com.bsit.codegeneration.mapper.BatchStepExecutionContextMapper;
import com.bsit.codegeneration.record.BatchStepExecution;
import com.bsit.codegeneration.mapper.BatchStepExecutionContextWithBatchStepExecutionMapper;
import com.bsit.codegeneration.record.BatchJobExecution;
import com.bsit.codegeneration.mapper.BatchStepExecutionContextWithBatchJobExecutionsMapper;

@RegisterRowMapper(BatchStepExecutionContextMapper.class)
public interface BatchStepExecutionContextDao {

    @SqlQuery("SELECT * FROM BATCH_STEP_EXECUTION_CONTEXT")
    public List<BatchStepExecutionContext> findAll();

    @SqlQuery("SELECT * FROM BATCH_STEP_EXECUTION_CONTEXT WHERE id = :id")
    public Optional<BatchStepExecutionContext> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO BATCH_STEP_EXECUTION_CONTEXT (STEP_EXECUTION_ID, SHORT_CONTEXT, SERIALIZED_CONTEXT) VALUES (:STEP_EXECUTION_ID, :SHORT_CONTEXT, :SERIALIZED_CONTEXT)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() BatchStepExecutionContext entity);

    @SqlUpdate("UPDATE BATCH_STEP_EXECUTION_CONTEXT SET STEP_EXECUTION_ID = :STEP_EXECUTION_ID, SHORT_CONTEXT = :SHORT_CONTEXT, SERIALIZED_CONTEXT = :SERIALIZED_CONTEXT WHERE id = :id")
    public int update(@BindBean() BatchStepExecutionContext entity);

    @SqlUpdate("DELETE FROM BATCH_STEP_EXECUTION_CONTEXT WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT b.*, b.* FROM BATCH_STEP_EXECUTION_CONTEXT b JOIN BATCH_STEP_EXECUTION b ON b.STEP_EXECUTION_ID = b.STEP_EXECUTION_ID WHERE b.id = :id")
    @RegisterRowMapper(BatchStepExecutionContextWithBatchStepExecutionMapper.class)
    public BatchStepExecutionContext findWithBatchStepExecution(@Bind("id") Long id);

    @SqlQuery("SELECT b.*, b.* FROM BATCH_STEP_EXECUTION_CONTEXT b JOIN BATCH_STEP_EXECUTION b ON b.id = b.JOB_EXECUTION_ID JOIN BATCH_JOB_EXECUTION b ON b.JOB_EXECUTION_ID = b.JOB_EXECUTION_ID WHERE b.id = :id")
    @RegisterRowMapper(BatchStepExecutionContextWithBatchJobExecutionsMapper.class)
    public List<BatchJobExecution> findWithBatchJobExecutions(@Bind("id") Long id);
}
