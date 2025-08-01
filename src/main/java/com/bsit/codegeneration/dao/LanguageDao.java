package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Language;
import com.bsit.codegeneration.mapper.LanguageMapper;
import com.bsit.codegeneration.record.Film;
import com.bsit.codegeneration.mapper.LanguageWithFilmsMapper;

@RegisterRowMapper(LanguageMapper.class)
public interface LanguageDao {

    @SqlQuery("SELECT * FROM language")
    public List<Language> findAll();

    @SqlQuery("SELECT * FROM language WHERE language_id = :language_id")
    public Optional<Language> findById(@Bind("language_id") String language_id);

    @SqlUpdate("INSERT INTO language (language_id, name, last_update) VALUES (:language_id, :name, :last_update)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Language entity);

    @SqlUpdate("UPDATE language SET language_id = :language_id, name = :name, last_update = :last_update WHERE language_id = :language_id")
    public int update(@BindBean() Language entity);

    @SqlUpdate("DELETE FROM language WHERE language_id = :language_id")
    public int delete(@Bind("language_id") String language_id);

    @SqlQuery("SELECT f.* FROM film f LEFT JOIN language l ON f.language_id = l.language_id WHERE f.language_id = :language_id")
    @RegisterRowMapper(LanguageWithFilmsMapper.class)
    public List<Film> findFilms(@Bind("language_id") String language_id);
}
