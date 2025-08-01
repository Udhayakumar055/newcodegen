package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Payment;
import com.bsit.codegeneration.mapper.PaymentMapper;
import com.bsit.codegeneration.record.Customer;
import com.bsit.codegeneration.mapper.PaymentWithCustomerMapper;
import com.bsit.codegeneration.record.Rental;
import com.bsit.codegeneration.mapper.PaymentWithRentalMapper;
import com.bsit.codegeneration.record.Staff;
import com.bsit.codegeneration.mapper.PaymentWithStaffMapper;

@RegisterRowMapper(PaymentMapper.class)
public interface PaymentDao {

    @SqlQuery("SELECT * FROM payment")
    public List<Payment> findAll();

    @SqlQuery("SELECT * FROM payment WHERE payment_id = :payment_id")
    public Optional<Payment> findById(@Bind("payment_id") String payment_id);

    @SqlUpdate("INSERT INTO payment (payment_id, customer_id, staff_id, rental_id, amount, payment_date) VALUES (:payment_id, :customer_id, :staff_id, :rental_id, :amount, :payment_date)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Payment entity);

    @SqlUpdate("UPDATE payment SET payment_id = :payment_id, customer_id = :customer_id, staff_id = :staff_id, rental_id = :rental_id, amount = :amount, payment_date = :payment_date WHERE payment_id = :payment_id")
    public int update(@BindBean() Payment entity);

    @SqlUpdate("DELETE FROM payment WHERE payment_id = :payment_id")
    public int delete(@Bind("payment_id") String payment_id);

    @SqlQuery("SELECT p.*, c.* FROM payment p JOIN customer c ON p.customer_id = c.customer_id WHERE p.payment_id = :payment_id")
    @RegisterRowMapper(PaymentWithCustomerMapper.class)
    public Payment findWithCustomer(@Bind("payment_id") String payment_id);

    @SqlQuery("SELECT p.*, r.* FROM payment p JOIN rental r ON p.rental_id = r.rental_id WHERE p.payment_id = :payment_id")
    @RegisterRowMapper(PaymentWithRentalMapper.class)
    public Payment findWithRental(@Bind("payment_id") String payment_id);

    @SqlQuery("SELECT p.*, s.* FROM payment p JOIN staff s ON p.staff_id = s.staff_id WHERE p.payment_id = :payment_id")
    @RegisterRowMapper(PaymentWithStaffMapper.class)
    public Payment findWithStaff(@Bind("payment_id") String payment_id);
}
