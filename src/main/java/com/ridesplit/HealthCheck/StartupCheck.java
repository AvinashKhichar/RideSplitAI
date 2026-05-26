package com.ridesplit.HealthCheck;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StartupCheck {

    private final JdbcTemplate jdbcTemplate;

    @PostConstruct
    public void checkDatabaseConnection() {

        try {

            Integer result = jdbcTemplate.queryForObject(
                    "SELECT 1",
                    Integer.class
            );

            System.out.println("Database Connected Successfully: " + result);

        } catch (Exception e) {

            System.out.println("Database Connection Failed");
            e.printStackTrace();
        }
    }
}
