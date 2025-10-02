package com.weather.WeatherAPI.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AirQuality {
    public double co;
    public double no2;
    public double o3;
    public int so2;
    @JsonProperty("pm2_5")
    public double pm25;
    public int pm10;
    @JsonProperty("us-epa-index")
    public int usepaindex;
    @JsonProperty("gb-deFra-index")
    public int gbdefraindex;

    public double getNo2() {
        return no2;
    }

    public void setNo2(double no2) {
        this.no2 = no2;
    }

    public double getO3() {
        return o3;
    }

    public void setO3(double o3) {
        this.o3 = o3;
    }

    public int getSo2() {
        return so2;
    }

    public void setSo2(int so2) {
        this.so2 = so2;
    }

    public double getPm2_5() {
        return pm25;
    }

    public void setPm2_5(double pm2_5) {
        this.pm25 = pm2_5;
    }

    public int getPm10() {
        return pm10;
    }

    public void setPm10(int pm10) {
        this.pm10 = pm10;
    }

    public int getUsepaindex() {
        return usepaindex;
    }

    public void setUsepaindex(int usepaindex) {
        this.usepaindex = usepaindex;
    }

    public int getGbdefraindex() {
        return gbdefraindex;
    }

    public void setGbdefraindex(int gbdefraindex) {
        this.gbdefraindex = gbdefraindex;
    }

    public double getCo() {
        return co;
    }

    public void setCo(double co) {
        this.co = co;
    }

    public AirQuality(double co, double no2, double o3, int so2, double pm2_5, int pm10, int usepaindex, int gbdefraindex) {
        this.co = co;
        this.no2 = no2;
        this.o3 = o3;
        this.so2 = so2;
        this.pm25 = pm2_5;
        this.pm10 = pm10;
        this.usepaindex = usepaindex;
        this.gbdefraindex = gbdefraindex;
    }
}
