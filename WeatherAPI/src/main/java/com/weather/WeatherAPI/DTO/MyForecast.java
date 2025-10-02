package com.weather.WeatherAPI.DTO;

import java.util.List;

public class MyForecast {

    private WeatherResponse weatherResponse;
    private List<DayTemp> daytemp;

    public WeatherResponse getWeatherResponse() {
        return weatherResponse;
    }

    public void setWeatherResponse(WeatherResponse weatherResponse) {
        this.weatherResponse = weatherResponse;
    }

    public List<DayTemp> getDaytemp() {
        return daytemp;
    }

    public void setDaytemp(List<DayTemp> daytemp) {
        this.daytemp = daytemp;
    }
}
