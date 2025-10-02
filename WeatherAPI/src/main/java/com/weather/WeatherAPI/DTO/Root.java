package com.weather.WeatherAPI.DTO;

public class Root {
    public Location location;
    public Current current;
    public Forecast forecast;

    public Forecast getForecast() {
        return forecast;
    }

    public void setForecast(Forecast forecast) {
        this.forecast = forecast;
    }

    public Current getCurrent() {
        return current;
    }

    public void setCurrent(Current current) {
        this.current = current;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public Root(Location location, Forecast forecast, Current current) {
        this.location = location;
        this.forecast = forecast;
        this.current = current;
    }
}
