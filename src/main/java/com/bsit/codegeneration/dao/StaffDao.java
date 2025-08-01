package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Staff;
import com.bsit.codegeneration.mapper.StaffMapper;
import com.bsit.codegeneration.record.Address;
import com.bsit.codegeneration.mapper.StaffWithAddressMapper;
import com.bsit.codegeneration.record.Store;
import com.bsit.codegeneration.mapper.StaffWithStoreMapper;
import com.bsit.codegeneration.record.Payment;
import com.bsit.codegeneration.mapper.StaffWithPaymentsMapper;
import com.bsit.codegeneration.record.Rental;
import com.bsit.codegeneration.mapper.StaffWithRentalsMapper;
import com.bsit.codegeneration.mapper.StaffWithStoresMapper;

@RegisterRowMapper(StaffMapper.class)
public interface StaffDao {

    @SqlQuery("SELECT * FROM staff")
    public List<Staff> findAll();

    @SqlQuery("SELECT * FROM staff WHERE staff_id = :staff_id")
    public Optional<Staff> findById(@Bind("staff_id") String staff_id);

    @SqlUpdate("INSERT INTO staff (staff_id, first_name, last_name, address_id, email, store_id, active, username, password, last_update, picture) VALUES (:staff_id, :first_name, :last_name, :address_id, :email, :store_id, :active, :username, :password, :last_update, :picture)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Staff entity);

    @SqlUpdate("UPDATE staff SET staff_id = :staff_id, first_name = :first_name, last_name = :last_name, address_id = :address_id, email = :email, store_id = :store_id, active = :active, username = :username, password = :password, last_update = :last_update, picture = :picture WHERE staff_id = :staff_id")
    public int update(@BindBean() Staff entity);

    @SqlUpdate("DELETE FROM staff WHERE staff_id = :staff_id")
    public int delete(@Bind("staff_id") String staff_id);

    @SqlQuery("SELECT s.*, a.* FROM staff s JOIN address a ON s.address_id = a.address_id WHERE s.staff_id = :staff_id")
    @RegisterRowMapper(StaffWithAddressMapper.class)
    public Staff findWithAddress(@Bind("staff_id") String staff_id);

    @SqlQuery("SELECT s.*, s.* FROM staff s JOIN store s ON s.store_id = s.store_id WHERE s.staff_id = :staff_id")
    @RegisterRowMapper(StaffWithStoreMapper.class)
    public Staff findWithStore(@Bind("staff_id") String staff_id);

    @SqlQuery("SELECT p.* FROM payment p LEFT JOIN staff s ON p.staff_id = s.staff_id WHERE p.staff_id = :staff_id")
    @RegisterRowMapper(StaffWithPaymentsMapper.class)
    public List<Payment> findPayments(@Bind("staff_id") String staff_id);

    @SqlQuery("SELECT r.* FROM rental r LEFT JOIN staff s ON r.staff_id = s.staff_id WHERE r.staff_id = :staff_id")
    @RegisterRowMapper(StaffWithRentalsMapper.class)
    public List<Rental> findRentals(@Bind("staff_id") String staff_id);

    @SqlQuery("SELECT s.* FROM store s LEFT JOIN staff s ON s.manager_staff_id = s.staff_id WHERE s.staff_id = :staff_id")
    @RegisterRowMapper(StaffWithStoresMapper.class)
    public List<Store> findStores(@Bind("staff_id") String staff_id);
}
