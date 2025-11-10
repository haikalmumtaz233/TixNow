package com.example.serverapp.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class AdminSeeder {
    @Bean
    CommandLineRunner seedAdmin(JdbcTemplate jdbc, BCryptPasswordEncoder encoder) {
        return args -> {
            String email = "admin@gmail.com";
            Integer n = jdbc.queryForObject("SELECT COUNT(*) FROM `user` WHERE user_email=?", Integer.class, email);
            if (n == null || n == 0) {
                String name = "Admin";
                String pass = encoder.encode("admin");
                String role = "ADMIN";
                jdbc.update(
                        "INSERT INTO `user`(user_name,user_password,user_email,user_role) VALUES(?,?,?,?)",
                        name, pass, email, role);
            }
        };
    }
}
