package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.AddInfo;
import com.bsit.codegeneration.mapper.AddInfoMapper;
import com.bsit.codegeneration.record.EmpInfo;
import com.bsit.codegeneration.mapper.AddInfoWithEmpInfoMapper;

@RegisterRowMapper(AddInfoMapper.class)
public interface AddInfoDao {

    @SqlQuery("SELECT * FROM ADD_INFO")
    public List<AddInfo> findAll();

    @SqlQuery("SELECT * FROM ADD_INFO WHERE ID = :ID")
    public Optional<AddInfo> findById(@Bind("ID") Long ID);

    @SqlUpdate("INSERT INTO ADD_INFO (ID, ADDRESS, EMPLOYEE_ID) VALUES (:ID, :ADDRESS, :EMPLOYEE_ID)")
    @GetGeneratedKeys()
    public Long insert(@BindBean() AddInfo entity);

    @SqlUpdate("UPDATE ADD_INFO SET ID = :ID, ADDRESS = :ADDRESS, EMPLOYEE_ID = :EMPLOYEE_ID WHERE ID = :ID")
    public int update(@BindBean() AddInfo entity);

    @SqlUpdate("DELETE FROM ADD_INFO WHERE ID = :ID")
    public int delete(@Bind("ID") Long ID);

    @SqlQuery("SELECT a.*, e.* FROM ADD_INFO a JOIN EMP_INFO e ON a.EMPLOYEE_ID = e.ID WHERE a.ID = :ID")
    @RegisterRowMapper(AddInfoWithEmpInfoMapper.class)
    public AddInfo findWithEmpInfo(@Bind("ID") Long ID);
}
