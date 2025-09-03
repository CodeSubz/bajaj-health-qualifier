// File: src/main/java/com/example/sqlwebhook/dto/SolutionRequest.java

package com.example.sqlwebhook.dto;

public class SolutionRequest {
    private String finalQuery;

    // Constructor, Getter, and Setter
    public SolutionRequest(String finalQuery) {
        this.finalQuery = finalQuery;
    }

    public String getFinalQuery() { return finalQuery; }
}