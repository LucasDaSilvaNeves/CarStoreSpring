package br.com.carstore.dto;


public class GreetingResponse {
    private String responseText;

    public GreetingResponse() {}

    public GreetingResponse(String responseText) {
        this.responseText = responseText;
    }

    public String getResponseText() { return responseText; }
    public void setResponseText(String responseText) { this.responseText = responseText; }
}