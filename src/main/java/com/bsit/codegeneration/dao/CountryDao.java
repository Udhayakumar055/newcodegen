package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Country;
import com.bsit.codegeneration.mapper.CountryMapper;
import com.bsit.codegeneration.mapper.CountryWithCountrysMapper;
import com.bsit.codegeneration.record.City;
import com.bsit.codegeneration.mapper.CountryWithCitysMapper;

@RegisterRowMapper(CountryMapper.class)
public interface CountryDao {

    @SqlQuery("SELECT * FROM country")
    public List<Country> findAll();

    @SqlQuery("SELECT * FROM country WHERE country_id = :country_id")
    public Optional<Country> findById(@Bind("country_id") String country_id);

    @SqlUpdate("INSERT INTO country (country_id, country, last_update) VALUES (:country_id, :country, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Country entity);

    @SqlUpdate("UPDATE country SET country_id = :country_id, country = :country, last_update = :last_update WHERE country_id = :country_id")
    public int update(@BindBean() Country entity);

    @SqlUpdate("DELETE FROM country WHERE country_id = :country_id")
    public int delete(@Bind("country_id") String country_id);

    @SqlQuery("SELECT c.*, c.* FROM country c JOIN city c ON c.country_id = c.country_id JOIN country c ON c.country_id = c.country_id WHERE c.country_id = :country_id")
    @RegisterRowMapper(CountryWithCountrysMapper.class)
    public List<Country> findWithCountrys(@Bind("country_id") String country_id);

    @SqlQuery("SELECT c.* FROM city c LEFT JOIN country c ON c.country_id = c.country_id WHERE c.country_id = :country_id")
    @RegisterRowMapper(CountryWithCitysMapper.class)
    public List<City> findCitys(@Bind("country_id") String country_id);
}
