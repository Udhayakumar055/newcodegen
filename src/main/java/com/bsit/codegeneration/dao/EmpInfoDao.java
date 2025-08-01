package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.EmpInfo;
import com.bsit.codegeneration.mapper.EmpInfoMapper;
import com.bsit.codegeneration.record.AddInfo;
import com.bsit.codegeneration.mapper.EmpInfoWithAddInfosMapper;

@RegisterRowMapper(EmpInfoMapper.class)
public interface EmpInfoDao {

    @SqlQuery("SELECT * FROM EMP_INFO")
    public List<EmpInfo> findAll();

    @SqlQuery("SELECT * FROM EMP_INFO WHERE ID = :ID")
    public Optional<EmpInfo> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO EMP_INFO (ID, NAME) VALUES (:ID, :NAME)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() EmpInfo entity);

    @SqlUpdate("UPDATE EMP_INFO SET ID = :ID, NAME = :NAME WHERE ID = :ID")
    public int update(@BindBean() EmpInfo entity);

    @SqlUpdate("DELETE FROM EMP_INFO WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT a.* FROM ADD_INFO a LEFT JOIN EMP_INFO e ON a.EMPLOYEE_ID = e.ID WHERE a.ID = :ID")
    @RegisterRowMapper(EmpInfoWithAddInfosMapper.class)
    public List<AddInfo> findAddInfos(@Bind("ID") Long ID);
}
