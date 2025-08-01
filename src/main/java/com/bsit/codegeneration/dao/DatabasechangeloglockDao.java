package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Databasechangeloglock;
import com.bsit.codegeneration.mapper.DatabasechangeloglockMapper;

@RegisterRowMapper(DatabasechangeloglockMapper.class)
public interface DatabasechangeloglockDao {

    @SqlQuery("SELECT * FROM DATABASECHANGELOGLOCK")
    public List<Databasechangeloglock> findAll();

    @SqlQuery("SELECT * FROM DATABASECHANGELOGLOCK WHERE ID = :ID")
    public Optional<Databasechangeloglock> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO DATABASECHANGELOGLOCK (ID, LOCKED, LOCKGRANTED, LOCKEDBY) VALUES (:ID, :LOCKED, :LOCKGRANTED, :LOCKEDBY)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() Databasechangeloglock entity);

    @SqlUpdate("UPDATE DATABASECHANGELOGLOCK SET ID = :ID, LOCKED = :LOCKED, LOCKGRANTED = :LOCKGRANTED, LOCKEDBY = :LOCKEDBY WHERE ID = :ID")
    public int update(@BindBean() Databasechangeloglock entity);

    @SqlUpdate("DELETE FROM DATABASECHANGELOGLOCK WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);
}
