package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Actor;
import com.bsit.codegeneration.mapper.ActorMapper;
import com.bsit.codegeneration.record.FilmActor;
import com.bsit.codegeneration.mapper.ActorWithFilmActorMapper;
import com.bsit.codegeneration.mapper.ActorWithFilmActorsMapper;

@RegisterRowMapper(ActorMapper.class)
public interface ActorDao {

    @SqlQuery("SELECT * FROM actor")
    public List<Actor> findAll();

    @SqlQuery("SELECT * FROM actor WHERE actor_id = :actor_id")
    public Optional<Actor> findById(@Bind("actor_id") String actor_id);

    @SqlUpdate("INSERT INTO actor (actor_id, first_name, last_name, last_update) VALUES (:actor_id, :first_name, :last_name, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Actor entity);

    @SqlUpdate("UPDATE actor SET actor_id = :actor_id, first_name = :first_name, last_name = :last_name, last_update = :last_update WHERE actor_id = :actor_id")
    public int update(@BindBean() Actor entity);

    @SqlUpdate("DELETE FROM actor WHERE actor_id = :actor_id")
    public int delete(@Bind("actor_id") String actor_id);

    @SqlQuery("SELECT a.*, f.* FROM actor a LEFT JOIN film_actor f ON a.actor_id = f.actor_id WHERE a.actor_id = :actor_id")
    @RegisterRowMapper(ActorWithFilmActorMapper.class)
    public List<FilmActor> findWithFilmActor(@Bind("actor_id") String actor_id);

    @SqlQuery("SELECT f.* FROM film_actor f LEFT JOIN actor a ON f.actor_id = a.actor_id WHERE f.actor_id = :actor_id")
    @RegisterRowMapper(ActorWithFilmActorsMapper.class)
    public List<FilmActor> findFilmActors(@Bind("actor_id") String actor_id);
}
