package com.example.weather.Controller;

import com.example.weather.Model.WetherModel;
import com.example.weather.Model.YearlyData;
import com.example.weather.Repository.WeatherRepository;
import com.example.weather.Service.DataMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class WeatherController {

    @Autowired
    private DataMapper dataMapper;

    @Autowired
    private WeatherRepository weatherRepository;

    @GetMapping("/getweather")
    public String getWeather() {
        dataMapper.saveData();
        return "sivaraj";
    }

    @GetMapping("get/day/{day}/{month}/{year}")
    public List<WetherModel> getFordate(@PathVariable int year , @PathVariable int day , @PathVariable int month) {
        return weatherRepository.getByDate( day, month,year);
    }

    @GetMapping("get/month/{month}/{year}")
    public List<WetherModel> getformonth(@PathVariable int year , @PathVariable int month) {
        return weatherRepository.getByMonth(month,year);
    }

    @GetMapping("get/year/{year}")
    public List<YearlyData> getforYear(@PathVariable int year) {
        return weatherRepository.getYearlyAnalysis(year);
    }
}
