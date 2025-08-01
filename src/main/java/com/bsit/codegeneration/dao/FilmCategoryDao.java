package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.FilmCategory;
import com.bsit.codegeneration.mapper.FilmCategoryMapper;
import com.bsit.codegeneration.record.Category;
import com.bsit.codegeneration.mapper.FilmCategoryWithCategoryMapper;
import com.bsit.codegeneration.record.Film;
import com.bsit.codegeneration.mapper.FilmCategoryWithFilmMapper;

@RegisterRowMapper(FilmCategoryMapper.class)
public interface FilmCategoryDao {

    @SqlQuery("SELECT * FROM film_category")
    public List<FilmCategory> findAll();

    @SqlQuery("SELECT * FROM film_category WHERE film_id = :film_id")
    public Optional<FilmCategory> findById(@Bind("film_id") String film_id);

    @SqlUpdate("INSERT INTO film_category (film_id, category_id, last_update) VALUES (:film_id, :category_id, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() FilmCategory entity);

    @SqlUpdate("UPDATE film_category SET film_id = :film_id, category_id = :category_id, last_update = :last_update WHERE film_id = :film_id")
    public int update(@BindBean() FilmCategory entity);

    @SqlUpdate("DELETE FROM film_category WHERE film_id = :film_id")
    public int delete(@Bind("film_id") String film_id);

    @SqlQuery("SELECT f.*, c.* FROM film_category f JOIN category c ON f.category_id = c.category_id WHERE f.film_id = :film_id")
    @RegisterRowMapper(FilmCategoryWithCategoryMapper.class)
    public FilmCategory findWithCategory(@Bind("film_id") String film_id);

    @SqlQuery("SELECT f.*, f.* FROM film_category f JOIN film f ON f.film_id = f.film_id WHERE f.film_id = :film_id")
    @RegisterRowMapper(FilmCategoryWithFilmMapper.class)
    public FilmCategory findWithFilm(@Bind("film_id") String film_id);
}
