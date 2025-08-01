package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Store;
import com.bsit.codegeneration.mapper.StoreMapper;
import com.bsit.codegeneration.record.Address;
import com.bsit.codegeneration.mapper.StoreWithAddressMapper;
import com.bsit.codegeneration.record.Staff;
import com.bsit.codegeneration.mapper.StoreWithStaffMapper;
import com.bsit.codegeneration.record.Customer;
import com.bsit.codegeneration.mapper.StoreWithCustomersMapper;
import com.bsit.codegeneration.record.Inventory;
import com.bsit.codegeneration.mapper.StoreWithInventorysMapper;
import com.bsit.codegeneration.mapper.StoreWithStaffsMapper;

@RegisterRowMapper(StoreMapper.class)
public interface StoreDao {

    @SqlQuery("SELECT * FROM store")
    public List<Store> findAll();

    @SqlQuery("SELECT * FROM store WHERE store_id = :store_id")
    public Optional<Store> findById(@Bind("store_id") String store_id);

    @SqlUpdate("INSERT INTO store (store_id, manager_staff_id, address_id, last_update) VALUES (:store_id, :manager_staff_id, :address_id, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Store entity);

    @SqlUpdate("UPDATE store SET store_id = :store_id, manager_staff_id = :manager_staff_id, address_id = :address_id, last_update = :last_update WHERE store_id = :store_id")
    public int update(@BindBean() Store entity);

    @SqlUpdate("DELETE FROM store WHERE store_id = :store_id")
    public int delete(@Bind("store_id") String store_id);

    @SqlQuery("SELECT s.*, a.* FROM store s JOIN address a ON s.address_id = a.address_id WHERE s.store_id = :store_id")
    @RegisterRowMapper(StoreWithAddressMapper.class)
    public Store findWithAddress(@Bind("store_id") String store_id);

    @SqlQuery("SELECT s.*, s.* FROM store s JOIN staff s ON s.manager_staff_id = s.staff_id WHERE s.store_id = :store_id")
    @RegisterRowMapper(StoreWithStaffMapper.class)
    public Store findWithStaff(@Bind("store_id") String store_id);

    @SqlQuery("SELECT c.* FROM customer c LEFT JOIN store s ON c.store_id = s.store_id WHERE c.store_id = :store_id")
    @RegisterRowMapper(StoreWithCustomersMapper.class)
    public List<Customer> findCustomers(@Bind("store_id") String store_id);

    @SqlQuery("SELECT i.* FROM inventory i LEFT JOIN store s ON i.store_id = s.store_id WHERE i.store_id = :store_id")
    @RegisterRowMapper(StoreWithInventorysMapper.class)
    public List<Inventory> findInventorys(@Bind("store_id") String store_id);

    @SqlQuery("SELECT s.* FROM staff s LEFT JOIN store s ON s.store_id = s.store_id WHERE s.store_id = :store_id")
    @RegisterRowMapper(StoreWithStaffsMapper.class)
    public List<Staff> findStaffs(@Bind("store_id") String store_id);
}
