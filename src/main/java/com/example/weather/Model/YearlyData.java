package com.example.weather.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class YearlyData {
    private int month;
    private double maxTemp;
    private double minTemp;
    private double avgTemp;
}
