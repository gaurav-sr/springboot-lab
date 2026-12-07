package com.gscode.springboot.books;

import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class BookRepository {

    private static final RowMapper<Book> MAPPER = (rs, i) ->
            new Book(rs.getString("title"), rs.getString("author"), rs.getString("summary"));

    private final JdbcTemplate jdbc;

    public BookRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /** Case-insensitive exact match on the title (the column is COLLATE NOCASE). */
    public Optional<Book> findByTitle(String title) {
        return jdbc.query("SELECT title, author, summary FROM book WHERE title = ?", MAPPER, title.trim())
                .stream().findFirst();
    }
}
