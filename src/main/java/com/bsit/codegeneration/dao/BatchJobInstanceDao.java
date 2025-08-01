package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.BatchJobInstance;
import com.bsit.codegeneration.mapper.BatchJobInstanceMapper;
import com.bsit.codegeneration.record.BatchJobExecution;
import com.bsit.codegeneration.mapper.BatchJobInstanceWithBatchJobExecutionsMapper;

@RegisterRowMapper(BatchJobInstanceMapper.class)
public interface BatchJobInstanceDao {

    @SqlQuery("SELECT * FROM BATCH_JOB_INSTANCE")
    public List<BatchJobInstance> findAll();

    @SqlQuery("SELECT * FROM BATCH_JOB_INSTANCE WHERE id = :id")
    public Optional<BatchJobInstance> findById(@Bind("id") Long id);

    @SqlUpdate("INSERT INTO BATCH_JOB_INSTANCE (JOB_INSTANCE_ID, VERSION, JOB_NAME, JOB_KEY) VALUES (:JOB_INSTANCE_ID, :VERSION, :JOB_NAME, :JOB_KEY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() BatchJobInstance entity);

    @SqlUpdate("UPDATE BATCH_JOB_INSTANCE SET JOB_INSTANCE_ID = :JOB_INSTANCE_ID, VERSION = :VERSION, JOB_NAME = :JOB_NAME, JOB_KEY = :JOB_KEY WHERE id = :id")
    public int update(@BindBean() BatchJobInstance entity);

    @SqlUpdate("DELETE FROM BATCH_JOB_INSTANCE WHERE id = :id")
    public int delete(@Bind("id") Long id);

    @SqlQuery("SELECT b.* FROM BATCH_JOB_EXECUTION b LEFT JOIN BATCH_JOB_INSTANCE b ON b.JOB_INSTANCE_ID = b.JOB_INSTANCE_ID WHERE b.JOB_INSTANCE_ID = :id")
    @RegisterRowMapper(BatchJobInstanceWithBatchJobExecutionsMapper.class)
    public List<BatchJobExecution> findBatchJobExecutions(@Bind("id") Long id);
}
