package com.weather.WeatherAPI.DTO;

public class WeatherResponse {
    private String city;
    private String region;
    private String country;
    private String condition;
    private Double temperature;

    public WeatherResponse(String city, String region, String condition, String country, Double temperature) {
        this.city = city;
        this.region = region;
        this.condition = condition;
        this.country = country;
        this.temperature = temperature;
    }

    public WeatherResponse() {

    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Double  getTemperature() {
        return temperature;
    }

    public void setTemperature(Double  temperature) {
        this.temperature = temperature;
    }


}
