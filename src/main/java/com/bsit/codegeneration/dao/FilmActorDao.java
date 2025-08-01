package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FilmActor;
import com.bsit.codegeneration.mapper.FilmActorMapper;
import com.bsit.codegeneration.record.Actor;
import com.bsit.codegeneration.mapper.FilmActorWithActorMapper;
import com.bsit.codegeneration.record.Film;
import com.bsit.codegeneration.mapper.FilmActorWithFilmMapper;

@RegisterRowMapper(FilmActorMapper.class)
public interface FilmActorDao {

    @SqlQuery("SELECT * FROM film_actor")
    public List<FilmActor> findAll();

    @SqlQuery("SELECT * FROM film_actor WHERE actor_id = :actor_id")
    public Optional<FilmActor> findById(@Bind("actor_id") String actor_id);

    @SqlUpdate("INSERT INTO film_actor (actor_id, film_id, last_update) VALUES (:actor_id, :film_id, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() FilmActor entity);

    @SqlUpdate("UPDATE film_actor SET actor_id = :actor_id, film_id = :film_id, last_update = :last_update WHERE actor_id = :actor_id")
    public int update(@BindBean() FilmActor entity);

    @SqlUpdate("DELETE FROM film_actor WHERE actor_id = :actor_id")
    public int delete(@Bind("actor_id") String actor_id);

    @SqlQuery("SELECT f.*, a.* FROM film_actor f JOIN actor a ON f.actor_id = a.actor_id WHERE f.actor_id = :actor_id")
    @RegisterRowMapper(FilmActorWithActorMapper.class)
    public FilmActor findWithActor(@Bind("actor_id") String actor_id);

    @SqlQuery("SELECT f.*, f.* FROM film_actor f JOIN film f ON f.film_id = f.film_id WHERE f.actor_id = :actor_id")
    @RegisterRowMapper(FilmActorWithFilmMapper.class)
    public FilmActor findWithFilm(@Bind("actor_id") String actor_id);
}
