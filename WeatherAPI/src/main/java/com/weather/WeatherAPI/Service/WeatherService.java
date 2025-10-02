package com.weather.WeatherAPI.Service;

import com.weather.WeatherAPI.DTO.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {

    RestTemplate restTemplate = new RestTemplate();
    @Value( "${weather.api.key}")
    public String apikey;
    @Value("${weather.api.forecast.url}")
    public String forecasturl;
    @Value( "${weather.api.url}")
    public String apiurl;

   public WeatherResponse getRootData(String city)
   {
       String url = apiurl+"?key="+apikey+"&q="+city;
       Root root = restTemplate.getForObject(url, Root.class);
       WeatherResponse response = new WeatherResponse();
       response.setCity(root.getLocation().name);
       response.setRegion(root.getLocation().region);
       response.setCountry(root.getLocation().country);
       String condition = root.getCurrent().getCondition().text;
       response.setCondition(condition);
       Double temp = root.getCurrent().getTemp_c();
       response.setTemperature(temp);

       return response;
   }

   public MyForecast getforecastData(String city, int days)
   {
       WeatherResponse response = getRootData(city);
       MyForecast forecast = new MyForecast();
       forecast.setWeatherResponse(response);
       List<DayTemp> daytemp = new ArrayList<>();
       String url = forecasturl+"?key="+apikey+"&q="+city+"&days="+days;
       Root root = restTemplate.getForObject(url,Root.class);
       ArrayList<Forecastday> forecastday = root.getForecast().getForecastday();
       for(Forecastday day : forecastday)
       {
           DayTemp d = new DayTemp();
           d.setDate(day.getDate());
           d.setAvg_temp(day.getDay().avgtemp_c);
           d.setMax_temp(day.getDay().maxtemp_c);
           d.setMin_temp(day.getDay().mintemp_c);

           //add each element avery time to the list of type daytemp so at last it can be transferred to the MyForecast object
           daytemp.add(d);
       }
       forecast.setDaytemp(daytemp);
       return forecast;
   }
}
