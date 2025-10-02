package com.weather.WeatherAPI.Controller;

import com.weather.WeatherAPI.DTO.MyForecast;
import com.weather.WeatherAPI.DTO.WeatherResponse;
import com.weather.WeatherAPI.Service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@CrossOrigin
public class WeatherController {
    @Autowired
    private WeatherService service;
    @GetMapping("/{city}")
    public WeatherResponse getWeather(@PathVariable String city)
    {
        return service.getRootData(city);
    }

   @GetMapping("/my/{city}")
   public WeatherResponse getCityWeather(@PathVariable String city)
   {
       return service.getRootData(city);
   }

    @GetMapping("/forecast")
    public MyForecast getCityForecast(@RequestParam String city, @RequestParam int days){
        return service.getforecastData(city,days);
    }

}
