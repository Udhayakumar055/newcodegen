package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Address;
import com.bsit.codegeneration.mapper.AddressMapper;
import com.bsit.codegeneration.record.City;
import com.bsit.codegeneration.mapper.AddressWithCityMapper;
import com.bsit.codegeneration.record.Customer;
import com.bsit.codegeneration.mapper.AddressWithCustomerMapper;
import com.bsit.codegeneration.record.Staff;
import com.bsit.codegeneration.mapper.AddressWithStaffMapper;
import com.bsit.codegeneration.record.Store;
import com.bsit.codegeneration.mapper.AddressWithStoreMapper;
import com.bsit.codegeneration.mapper.AddressWithCustomersMapper;
import com.bsit.codegeneration.mapper.AddressWithStaffsMapper;
import com.bsit.codegeneration.mapper.AddressWithStoresMapper;

@RegisterRowMapper(AddressMapper.class)
public interface AddressDao {

    @SqlQuery("SELECT * FROM address")
    public List<Address> findAll();

    @SqlQuery("SELECT * FROM address WHERE address_id = :address_id")
    public Optional<Address> findById(@Bind("address_id") String address_id);

    @SqlUpdate("INSERT INTO address (address_id, address, address2, district, city_id, postal_code, phone, last_update) VALUES (:address_id, :address, :address2, :district, :city_id, :postal_code, :phone, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Address entity);

    @SqlUpdate("UPDATE address SET address_id = :address_id, address = :address, address2 = :address2, district = :district, city_id = :city_id, postal_code = :postal_code, phone = :phone, last_update = :last_update WHERE address_id = :address_id")
    public int update(@BindBean() Address entity);

    @SqlUpdate("DELETE FROM address WHERE address_id = :address_id")
    public int delete(@Bind("address_id") String address_id);

    @SqlQuery("SELECT a.*, c.* FROM address a JOIN city c ON a.city_id = c.city_id WHERE a.address_id = :address_id")
    @RegisterRowMapper(AddressWithCityMapper.class)
    public Address findWithCity(@Bind("address_id") String address_id);

    @SqlQuery("SELECT a.*, c.* FROM address a LEFT JOIN customer c ON a.address_id = c.address_id WHERE a.address_id = :address_id")
    @RegisterRowMapper(AddressWithCustomerMapper.class)
    public List<Customer> findWithCustomer(@Bind("address_id") String address_id);

    @SqlQuery("SELECT a.*, s.* FROM address a LEFT JOIN staff s ON a.address_id = s.address_id WHERE a.address_id = :address_id")
    @RegisterRowMapper(AddressWithStaffMapper.class)
    public List<Staff> findWithStaff(@Bind("address_id") String address_id);

    @SqlQuery("SELECT a.*, s.* FROM address a LEFT JOIN store s ON a.address_id = s.address_id WHERE a.address_id = :address_id")
    @RegisterRowMapper(AddressWithStoreMapper.class)
    public List<Store> findWithStore(@Bind("address_id") String address_id);

    @SqlQuery("SELECT c.* FROM customer c LEFT JOIN address a ON c.address_id = a.address_id WHERE c.address_id = :address_id")
    @RegisterRowMapper(AddressWithCustomersMapper.class)
    public List<Customer> findCustomers(@Bind("address_id") String address_id);

    @SqlQuery("SELECT s.* FROM staff s LEFT JOIN address a ON s.address_id = a.address_id WHERE s.address_id = :address_id")
    @RegisterRowMapper(AddressWithStaffsMapper.class)
    public List<Staff> findStaffs(@Bind("address_id") String address_id);

    @SqlQuery("SELECT s.* FROM store s LEFT JOIN address a ON s.address_id = a.address_id WHERE s.address_id = :address_id")
    @RegisterRowMapper(AddressWithStoresMapper.class)
    public List<Store> findStores(@Bind("address_id") String address_id);
}
