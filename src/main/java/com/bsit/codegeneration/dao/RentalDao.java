package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Rental;
import com.bsit.codegeneration.mapper.RentalMapper;
import com.bsit.codegeneration.record.Customer;
import com.bsit.codegeneration.mapper.RentalWithCustomerMapper;
import com.bsit.codegeneration.record.Inventory;
import com.bsit.codegeneration.mapper.RentalWithInventoryMapper;
import com.bsit.codegeneration.record.Staff;
import com.bsit.codegeneration.mapper.RentalWithStaffMapper;
import com.bsit.codegeneration.record.Payment;
import com.bsit.codegeneration.mapper.RentalWithPaymentsMapper;

@RegisterRowMapper(RentalMapper.class)
public interface RentalDao {

    @SqlQuery("SELECT * FROM rental")
    public List<Rental> findAll();

    @SqlQuery("SELECT * FROM rental WHERE rental_id = :rental_id")
    public Optional<Rental> findById(@Bind("rental_id") String rental_id);

    @SqlUpdate("INSERT INTO rental (rental_id, rental_date, inventory_id, customer_id, return_date, staff_id, last_update) VALUES (:rental_id, :rental_date, :inventory_id, :customer_id, :return_date, :staff_id, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Rental entity);

    @SqlUpdate("UPDATE rental SET rental_id = :rental_id, rental_date = :rental_date, inventory_id = :inventory_id, customer_id = :customer_id, return_date = :return_date, staff_id = :staff_id, last_update = :last_update WHERE rental_id = :rental_id")
    public int update(@BindBean() Rental entity);

    @SqlUpdate("DELETE FROM rental WHERE rental_id = :rental_id")
    public int delete(@Bind("rental_id") String rental_id);

    @SqlQuery("SELECT r.*, c.* FROM rental r JOIN customer c ON r.customer_id = c.customer_id WHERE r.rental_id = :rental_id")
    @RegisterRowMapper(RentalWithCustomerMapper.class)
    public Rental findWithCustomer(@Bind("rental_id") String rental_id);

    @SqlQuery("SELECT r.*, i.* FROM rental r JOIN inventory i ON r.inventory_id = i.inventory_id WHERE r.rental_id = :rental_id")
    @RegisterRowMapper(RentalWithInventoryMapper.class)
    public Rental findWithInventory(@Bind("rental_id") String rental_id);

    @SqlQuery("SELECT r.*, s.* FROM rental r JOIN staff s ON r.staff_id = s.staff_id WHERE r.rental_id = :rental_id")
    @RegisterRowMapper(RentalWithStaffMapper.class)
    public Rental findWithStaff(@Bind("rental_id") String rental_id);

    @SqlQuery("SELECT p.* FROM payment p LEFT JOIN rental r ON p.rental_id = r.rental_id WHERE p.rental_id = :rental_id")
    @RegisterRowMapper(RentalWithPaymentsMapper.class)
    public List<Payment> findPayments(@Bind("rental_id") String rental_id);
}
