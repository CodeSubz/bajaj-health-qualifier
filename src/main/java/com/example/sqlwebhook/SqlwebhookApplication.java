// File: src/main/java/com/example/sqlwebhook/SqlwebhookApplication.java

package com.example.sqlwebhook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class SqlwebhookApplication {

    public static void main(String[] args) {
        SpringApplication.run(SqlwebhookApplication.class, args);
    }

    @Bean // This annotation tells Spring to manage this object
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}