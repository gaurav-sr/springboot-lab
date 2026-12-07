package com.gscode.springboot.books;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(properties = "spring.datasource.url=jdbc:sqlite:target/books-test.db")
@AutoConfigureMockMvc
class BookControllerTest {

    @Autowired
    MockMvc mvc;

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void seedsFiftyBooks() {
        assertEquals(50, jdbc.queryForObject("SELECT COUNT(*) FROM book", Integer.class));
    }

    @Test
    void returnsAuthorAndSummaryCaseInsensitively() throws Exception {
        mvc.perform(get("/api/books").param("name", "  dune "))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Dune"))
                .andExpect(jsonPath("$.author").value("Frank Herbert"))
                .andExpect(jsonPath("$.summary").isNotEmpty());
    }

    @Test
    void unknownBookIs404() throws Exception {
        mvc.perform(get("/api/books").param("name", "Not A Real Book"))
                .andExpect(status().isNotFound());
    }

    @Test
    void blankNameIs400() throws Exception {
        mvc.perform(get("/api/books").param("name", " "))
                .andExpect(status().isBadRequest());
    }
}
