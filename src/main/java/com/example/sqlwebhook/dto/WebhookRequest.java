// File: src/main/java/com/example/sqlwebhook/dto/WebhookRequest.java

package com.example.sqlwebhook.dto;

public class WebhookRequest {
    private String name;
    private String regNo;
    private String email;

    // Constructors, Getters, and Setters
    public WebhookRequest(String name, String regNo, String email) {
        this.name = name;
        this.regNo = regNo;
        this.email = email;
    }

    public String getName() { return name; }
    public String getRegNo() { return regNo; }
    public String getEmail() { return email; }
}