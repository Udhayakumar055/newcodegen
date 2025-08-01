package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Inventory;
import com.bsit.codegeneration.mapper.InventoryMapper;
import com.bsit.codegeneration.record.Film;
import com.bsit.codegeneration.mapper.InventoryWithFilmMapper;
import com.bsit.codegeneration.record.Store;
import com.bsit.codegeneration.mapper.InventoryWithStoreMapper;
import com.bsit.codegeneration.record.Rental;
import com.bsit.codegeneration.mapper.InventoryWithRentalMapper;
import com.bsit.codegeneration.mapper.InventoryWithRentalsMapper;

@RegisterRowMapper(InventoryMapper.class)
public interface InventoryDao {

    @SqlQuery("SELECT * FROM inventory")
    public List<Inventory> findAll();

    @SqlQuery("SELECT * FROM inventory WHERE inventory_id = :inventory_id")
    public Optional<Inventory> findById(@Bind("inventory_id") String inventory_id);

    @SqlUpdate("INSERT INTO inventory (inventory_id, film_id, store_id, last_update) VALUES (:inventory_id, :film_id, :store_id, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Inventory entity);

    @SqlUpdate("UPDATE inventory SET inventory_id = :inventory_id, film_id = :film_id, store_id = :store_id, last_update = :last_update WHERE inventory_id = :inventory_id")
    public int update(@BindBean() Inventory entity);

    @SqlUpdate("DELETE FROM inventory WHERE inventory_id = :inventory_id")
    public int delete(@Bind("inventory_id") String inventory_id);

    @SqlQuery("SELECT i.*, f.* FROM inventory i JOIN film f ON i.film_id = f.film_id WHERE i.inventory_id = :inventory_id")
    @RegisterRowMapper(InventoryWithFilmMapper.class)
    public Inventory findWithFilm(@Bind("inventory_id") String inventory_id);

    @SqlQuery("SELECT i.*, s.* FROM inventory i JOIN store s ON i.store_id = s.store_id WHERE i.inventory_id = :inventory_id")
    @RegisterRowMapper(InventoryWithStoreMapper.class)
    public Inventory findWithStore(@Bind("inventory_id") String inventory_id);

    @SqlQuery("SELECT i.*, r.* FROM inventory i LEFT JOIN rental r ON i.inventory_id = r.inventory_id WHERE i.inventory_id = :inventory_id")
    @RegisterRowMapper(InventoryWithRentalMapper.class)
    public List<Rental> findWithRental(@Bind("inventory_id") String inventory_id);

    @SqlQuery("SELECT r.* FROM rental r LEFT JOIN inventory i ON r.inventory_id = i.inventory_id WHERE r.inventory_id = :inventory_id")
    @RegisterRowMapper(InventoryWithRentalsMapper.class)
    public List<Rental> findRentals(@Bind("inventory_id") String inventory_id);
}
