package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Customer;
import com.bsit.codegeneration.mapper.CustomerMapper;
import com.bsit.codegeneration.record.Address;
import com.bsit.codegeneration.mapper.CustomerWithAddressMapper;
import com.bsit.codegeneration.record.Store;
import com.bsit.codegeneration.mapper.CustomerWithStoreMapper;
import com.bsit.codegeneration.record.Payment;
import com.bsit.codegeneration.mapper.CustomerWithPaymentMapper;
import com.bsit.codegeneration.record.Rental;
import com.bsit.codegeneration.mapper.CustomerWithRentalMapper;
import com.bsit.codegeneration.mapper.CustomerWithPaymentsMapper;
import com.bsit.codegeneration.mapper.CustomerWithRentalsMapper;

@RegisterRowMapper(CustomerMapper.class)
public interface CustomerDao {

    @SqlQuery("SELECT * FROM customer")
    public List<Customer> findAll();

    @SqlQuery("SELECT * FROM customer WHERE customer_id = :customer_id")
    public Optional<Customer> findById(@Bind("customer_id") String customer_id);

    @SqlUpdate("INSERT INTO customer (customer_id, store_id, first_name, last_name, email, address_id, active, create_date, last_update) VALUES (:customer_id, :store_id, :first_name, :last_name, :email, :address_id, :active, :create_date, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Customer entity);

    @SqlUpdate("UPDATE customer SET customer_id = :customer_id, store_id = :store_id, first_name = :first_name, last_name = :last_name, email = :email, address_id = :address_id, active = :active, create_date = :create_date, last_update = :last_update WHERE customer_id = :customer_id")
    public int update(@BindBean() Customer entity);

    @SqlUpdate("DELETE FROM customer WHERE customer_id = :customer_id")
    public int delete(@Bind("customer_id") String customer_id);

    @SqlQuery("SELECT c.*, a.* FROM customer c JOIN address a ON c.address_id = a.address_id WHERE c.customer_id = :customer_id")
    @RegisterRowMapper(CustomerWithAddressMapper.class)
    public Customer findWithAddress(@Bind("customer_id") String customer_id);

    @SqlQuery("SELECT c.*, s.* FROM customer c JOIN store s ON c.store_id = s.store_id WHERE c.customer_id = :customer_id")
    @RegisterRowMapper(CustomerWithStoreMapper.class)
    public Customer findWithStore(@Bind("customer_id") String customer_id);

    @SqlQuery("SELECT c.*, p.* FROM customer c LEFT JOIN payment p ON c.customer_id = p.customer_id WHERE c.customer_id = :customer_id")
    @RegisterRowMapper(CustomerWithPaymentMapper.class)
    public List<Payment> findWithPayment(@Bind("customer_id") String customer_id);

    @SqlQuery("SELECT c.*, r.* FROM customer c LEFT JOIN rental r ON c.customer_id = r.customer_id WHERE c.customer_id = :customer_id")
    @RegisterRowMapper(CustomerWithRentalMapper.class)
    public List<Rental> findWithRental(@Bind("customer_id") String customer_id);

    @SqlQuery("SELECT p.* FROM payment p LEFT JOIN customer c ON p.customer_id = c.customer_id WHERE p.customer_id = :customer_id")
    @RegisterRowMapper(CustomerWithPaymentsMapper.class)
    public List<Payment> findPayments(@Bind("customer_id") String customer_id);

    @SqlQuery("SELECT r.* FROM rental r LEFT JOIN customer c ON r.customer_id = c.customer_id WHERE r.customer_id = :customer_id")
    @RegisterRowMapper(CustomerWithRentalsMapper.class)
    public List<Rental> findRentals(@Bind("customer_id") String customer_id);
}
