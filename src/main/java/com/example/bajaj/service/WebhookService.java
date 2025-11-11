package com.example.bajaj.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.bajaj.model.GenerateRequest;
import com.example.bajaj.model.GenerateResponse;
import com.example.bajaj.model.SubmitRequest;

@Service
public class WebhookService {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String name = "Prayashi Verma";
    private final String regNo = "PES1UG22CS446";
    private final String email = "sss.prayashi123@gmail.com";

    private final String generateUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

    public void executeFlow() {
        try {

            GenerateRequest genReq = new GenerateRequest(name, regNo, email);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<GenerateRequest> requestEntity = new HttpEntity<>(genReq, headers);

            System.out.println("Sending generateWebhook request...");
            ResponseEntity<GenerateResponse> resp = restTemplate.exchange(
                    generateUrl, HttpMethod.POST, requestEntity, GenerateResponse.class);

            if (resp.getStatusCode() != HttpStatus.OK) {
                System.err.println("❌ Failed to generate webhook, status: " + resp.getStatusCode());
                return;
            }

            GenerateResponse body = resp.getBody();
            if (body == null || body.getWebhook() == null || body.getAccessToken() == null) {
                System.err.println("❌ Invalid response from generateWebhook: " + body);
                return;
            }

            String webhookUrl = body.getWebhook();
            String accessToken = body.getAccessToken();

            System.out.println("✅ Received webhook: " + webhookUrl);
            System.out.println("✅ Received access token: " + (accessToken.length() > 10
                    ? accessToken.substring(0, 10) + "..."
                    : accessToken));

            // 2️⃣ Generate your SQL query based on regNo
            String finalSQL = pickFinalQueryForRegNo(regNo);
            System.out.println("🧾 Final SQL to submit:\n" + finalSQL);

            // 3️⃣ Build submission request
            SubmitRequest submitBody = new SubmitRequest(finalSQL);
            HttpHeaders submitHeaders = new HttpHeaders();
            submitHeaders.setContentType(MediaType.APPLICATION_JSON);
            submitHeaders.set("Authorization", accessToken);

            HttpEntity<SubmitRequest> submitEntity = new HttpEntity<>(submitBody, submitHeaders);

            System.out.println("🚀 Submitting final query to webhook...");
            ResponseEntity<String> submitResp = restTemplate.exchange(
                    webhookUrl, HttpMethod.POST, submitEntity, String.class);

            System.out.println("✅ Submit response status: " + submitResp.getStatusCode());
            System.out.println("✅ Submit response body: " + submitResp.getBody());

        } catch (Exception e) {
            System.err.println("❌ Error in webhook flow: " + e.getMessage());
            e.printStackTrace();
        }
    }


    private String pickFinalQueryForRegNo(String regNo) {
        char lastChar = regNo.trim().charAt(regNo.trim().length() - 1);
        int lastDigit = Character.getNumericValue(lastChar);
        boolean isEven = (lastDigit % 2 == 0);

        if (isEven) {

    return "SELECT e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME, COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT "
         + "FROM EMPLOYEE e1 JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID "
         + "LEFT JOIN EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT AND e2.DOB > e1.DOB "
         + "GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME "
         + "ORDER BY e1.EMP_ID DESC";
}
        else {

            return "-- Question 1 SQL goes here";
        }
    }
}
