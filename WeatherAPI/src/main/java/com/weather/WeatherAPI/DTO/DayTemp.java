package com.weather.WeatherAPI.DTO;

public class DayTemp {

    private String date;
    private Double max_temp;
    private Double min_temp;
    private Double avg_temp;

    public DayTemp(String date, Double max_temp, Double min_temp, Double avg_temp) {
        this.date = date;
        this.max_temp = max_temp;
        this.min_temp = min_temp;
        this.avg_temp = avg_temp;
    }

    public DayTemp() {

    }



    public String getDate() {
        return date;
    }

    public void setDate(String  date) {
        this.date = date;
    }

    public Double getMin_temp() {
        return min_temp;
    }

    public void setMin_temp(Double min_temp) {
        this.min_temp = min_temp;
    }

    public Double getMax_temp() {
        return max_temp;
    }

    public void setMax_temp(Double max_temp) {
        this.max_temp = max_temp;
    }

    public Double getAvg_temp(double avgtempC) {
        return avg_temp;
    }

    public void setAvg_temp(Double avg_temp) {
        this.avg_temp = avg_temp;
    }
}
