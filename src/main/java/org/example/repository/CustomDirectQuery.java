package org.example.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

@Repository
public class CustomDirectQuery {

    @PersistenceContext
    private EntityManager entityManager;

    private int executeUserUpdateQuery(String query  ) {
        return entityManager.createNativeQuery(query)
                .executeUpdate();
    }

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public  List<String> getAllUsernames() throws SQLException {
        String sql = "SELECT name FROM sample";
        List<String> usernames = new ArrayList<>();
        // Pass a custom ResultSetExtractor to extract raw data
        return  jdbcTemplate.query(sql, (ResultSet rs) -> {

                    while (rs.next()) {
                        // Read from the active ResultSet directly
                        usernames.add(rs.getString("name"));
                    }
                    return usernames;
                }
         );
    }

}
