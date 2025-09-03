// File: src/main/java/com/example/sqlwebhook/service/AppService.java

package com.example.sqlwebhook.service;

import com.example.sqlwebhook.dto.SolutionRequest;
import com.example.sqlwebhook.dto.WebhookRequest;
import com.example.sqlwebhook.dto.WebhookResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AppService implements CommandLineRunner {

    @Autowired // Spring injects the RestTemplate bean we defined earlier
    private RestTemplate restTemplate;

    // URLs from the documentation
    private final String GENERATE_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    private final String SUBMIT_SOLUTION_BASE_URL = "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA"; // The response might provide a full URL

    @Override
    public void run(String... args) throws Exception {
        System.out.println("🚀 Application has started! The webhook logic will run now.");
        try {
            executeWebhookFlow();
        } catch (Exception e) {
            System.err.println("An error occurred during the webhook flow: " + e.getMessage());
        }
    }

    private void executeWebhookFlow() {
        // --- Step 1: Generate the Webhook ---
        System.out.println("Step 1: Generating webhook...");
        WebhookRequest requestBody = new WebhookRequest("Harshit Ramesh Savanur", "1RV23CD402", "harshith.savanur01@gmail.com");

        WebhookResponse initialResponse = restTemplate.postForObject(GENERATE_WEBHOOK_URL, requestBody, WebhookResponse.class);

        if (initialResponse == null || initialResponse.getAccessToken() == null) {
            System.err.println("Failed to get a valid response from the webhook generation endpoint.");
            return;
        }

        String accessToken = initialResponse.getAccessToken();
        System.out.println("✅ Webhook generated successfully! Access Token received.");

        // --- Step 2: Determine which SQL query to use ---
        String regNo = requestBody.getRegNo();
        int lastTwoDigits = Integer.parseInt(regNo.substring(regNo.length() - 2));

        String finalSqlQuery;
        if (lastTwoDigits % 2 != 0) {
            // ODD Number: Question 1
            finalSqlQuery = "PASTE YOUR SQL QUERY FOR QUESTION 1 HERE"; // This part is not used for your regNo
        } else {
            // EVEN Number: Question 2
            finalSqlQuery = "SELECT e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME, (SELECT COUNT(e2.EMP_ID) FROM EMPLOYEE e2 WHERE e2.DEPARTMENT = e1.DEPARTMENT AND e2.DOB > e1.DOB) AS YOUNGER_EMPLOYEES_COUNT FROM EMPLOYEE e1 JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID ORDER BY e1.EMP_ID DESC;";
        }
        System.out.println("Step 2: SQL Query for EVEN registration number has been set.");


        // --- Step 3: Submit the Final Query ---
        System.out.println("Step 3: Submitting the final SQL query...");
        SolutionRequest solutionBody = new SolutionRequest(finalSqlQuery);

        // Set up headers for the second request
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", accessToken);

        HttpEntity<SolutionRequest> entity = new HttpEntity<>(solutionBody, headers);

        String submissionUrl = initialResponse.getWebhookUrl() != null ? initialResponse.getWebhookUrl() : SUBMIT_SOLUTION_BASE_URL;

        ResponseEntity<String> finalResponse = restTemplate.exchange(submissionUrl, HttpMethod.POST, entity, String.class);

        System.out.println("✅ Final solution submitted!");
        System.out.println("Status Code: " + finalResponse.getStatusCode());
        System.out.println("Response Body: " + finalResponse.getBody());
    }
}