package br.com.carstore.dto;


public class GreetingRequest {
    private String firstName;
    private Integer yearsOld;

    public GreetingRequest() {}

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public Integer getYearsOld() { return yearsOld; }
    public void setYearsOld(Integer yearsOld) { this.yearsOld = yearsOld; }
}