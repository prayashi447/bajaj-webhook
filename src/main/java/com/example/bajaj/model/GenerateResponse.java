package com.example.bajaj.model;

public class GenerateResponse {
    private String webhook;
    private String accessToken;

    public GenerateResponse() {}

    public String getWebhook() { return webhook; }
    public void setWebhook(String webhook) { this.webhook = webhook; }

    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }
}
