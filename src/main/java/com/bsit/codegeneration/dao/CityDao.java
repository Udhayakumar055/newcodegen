package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.City;
import com.bsit.codegeneration.mapper.CityMapper;
import com.bsit.codegeneration.record.Country;
import com.bsit.codegeneration.mapper.CityWithCountryMapper;
import com.bsit.codegeneration.record.Address;
import com.bsit.codegeneration.mapper.CityWithAddresssMapper;

@RegisterRowMapper(CityMapper.class)
public interface CityDao {

    @SqlQuery("SELECT * FROM city")
    public List<City> findAll();

    @SqlQuery("SELECT * FROM city WHERE city_id = :city_id")
    public Optional<City> findById(@Bind("city_id") String city_id);

    @SqlUpdate("INSERT INTO city (city_id, city, country_id, last_update) VALUES (:city_id, :city, :country_id, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() City entity);

    @SqlUpdate("UPDATE city SET city_id = :city_id, city = :city, country_id = :country_id, last_update = :last_update WHERE city_id = :city_id")
    public int update(@BindBean() City entity);

    @SqlUpdate("DELETE FROM city WHERE city_id = :city_id")
    public int delete(@Bind("city_id") String city_id);

    @SqlQuery("SELECT c.*, c.* FROM city c JOIN country c ON c.country_id = c.country_id WHERE c.city_id = :city_id")
    @RegisterRowMapper(CityWithCountryMapper.class)
    public City findWithCountry(@Bind("city_id") String city_id);

    @SqlQuery("SELECT a.* FROM address a LEFT JOIN city c ON a.city_id = c.city_id WHERE a.city_id = :city_id")
    @RegisterRowMapper(CityWithAddresssMapper.class)
    public List<Address> findAddresss(@Bind("city_id") String city_id);
}
