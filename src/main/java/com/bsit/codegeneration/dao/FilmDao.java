package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Film;
import com.bsit.codegeneration.mapper.FilmMapper;
import com.bsit.codegeneration.record.Language;
import com.bsit.codegeneration.mapper.FilmWithLanguageMapper;
import com.bsit.codegeneration.record.FilmActor;
import com.bsit.codegeneration.mapper.FilmWithFilmActorMapper;
import com.bsit.codegeneration.record.FilmCategory;
import com.bsit.codegeneration.mapper.FilmWithFilmCategoryMapper;
import com.bsit.codegeneration.record.Inventory;
import com.bsit.codegeneration.mapper.FilmWithInventoryMapper;
import com.bsit.codegeneration.mapper.FilmWithFilmActorsMapper;
import com.bsit.codegeneration.mapper.FilmWithFilmCategorysMapper;
import com.bsit.codegeneration.mapper.FilmWithInventorysMapper;

@RegisterRowMapper(FilmMapper.class)
public interface FilmDao {

    @SqlQuery("SELECT * FROM film")
    public List<Film> findAll();

    @SqlQuery("SELECT * FROM film WHERE film_id = :film_id")
    public Optional<Film> findById(@Bind("film_id") String film_id);

    @SqlUpdate("INSERT INTO film (film_id, title, description, release_year, language_id, original_language_id, rental_duration, rental_rate, length, replacement_cost, rating, special_features, last_update) VALUES (:film_id, :title, :description, :release_year, :language_id, :original_language_id, :rental_duration, :rental_rate, :length, :replacement_cost, :rating, :special_features, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Film entity);

    @SqlUpdate("UPDATE film SET film_id = :film_id, title = :title, description = :description, release_year = :release_year, language_id = :language_id, original_language_id = :original_language_id, rental_duration = :rental_duration, rental_rate = :rental_rate, length = :length, replacement_cost = :replacement_cost, rating = :rating, special_features = :special_features, last_update = :last_update WHERE film_id = :film_id")
    public int update(@BindBean() Film entity);

    @SqlUpdate("DELETE FROM film WHERE film_id = :film_id")
    public int delete(@Bind("film_id") String film_id);

    @SqlQuery("SELECT f.*, l.* FROM film f JOIN language l ON f.language_id = l.language_id WHERE f.film_id = :film_id")
    @RegisterRowMapper(FilmWithLanguageMapper.class)
    public Film findWithLanguage(@Bind("film_id") String film_id);

    @SqlQuery("SELECT f.*, f.* FROM film f LEFT JOIN film_actor f ON f.film_id = f.film_id WHERE f.film_id = :film_id")
    @RegisterRowMapper(FilmWithFilmActorMapper.class)
    public List<FilmActor> findWithFilmActor(@Bind("film_id") String film_id);

    @SqlQuery("SELECT f.*, f.* FROM film f LEFT JOIN film_category f ON f.film_id = f.film_id WHERE f.film_id = :film_id")
    @RegisterRowMapper(FilmWithFilmCategoryMapper.class)
    public List<FilmCategory> findWithFilmCategory(@Bind("film_id") String film_id);

    @SqlQuery("SELECT f.*, i.* FROM film f LEFT JOIN inventory i ON f.film_id = i.film_id WHERE f.film_id = :film_id")
    @RegisterRowMapper(FilmWithInventoryMapper.class)
    public List<Inventory> findWithInventory(@Bind("film_id") String film_id);

    @SqlQuery("SELECT f.* FROM film_actor f LEFT JOIN film f ON f.film_id = f.film_id WHERE f.film_id = :film_id")
    @RegisterRowMapper(FilmWithFilmActorsMapper.class)
    public List<FilmActor> findFilmActors(@Bind("film_id") String film_id);

    @SqlQuery("SELECT f.* FROM film_category f LEFT JOIN film f ON f.film_id = f.film_id WHERE f.film_id = :film_id")
    @RegisterRowMapper(FilmWithFilmCategorysMapper.class)
    public List<FilmCategory> findFilmCategorys(@Bind("film_id") String film_id);

    @SqlQuery("SELECT i.* FROM inventory i LEFT JOIN film f ON i.film_id = f.film_id WHERE i.film_id = :film_id")
    @RegisterRowMapper(FilmWithInventorysMapper.class)
    public List<Inventory> findInventorys(@Bind("film_id") String film_id);
}
