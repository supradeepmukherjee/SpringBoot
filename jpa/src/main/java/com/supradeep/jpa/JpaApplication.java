package com.supradeep.jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
@EnableCaching
public class JpaApplication {

    public static void main(String[] args) {
        System.out.println("password: " + new BCryptPasswordEncoder().encode("password"));
        System.out.println("adminpassword: " + new BCryptPasswordEncoder().encode("adminpassword"));
        SpringApplication.run(JpaApplication.class, args);
    }

}
