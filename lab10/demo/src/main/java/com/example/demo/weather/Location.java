package com.example.demo.weather;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;


@Entity
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private String country;

    
    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WeatherData> weatherDataList = new ArrayList<>();
    
    public Location() {
    }

    public Location(String city, String country) {
        this.city = city;
        this.country = country;
    }

    

    public Long getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public List<WeatherData> getWeatherDataList() {
        return weatherDataList;
    }

    public void setWeatherDataList(List<WeatherData> weatherDataList) {
        this.weatherDataList = weatherDataList;
    }

    
    public void addWeatherData(WeatherData data) {
        weatherDataList.add(data);
        data.setLocation(this);
    }

    public void removeWeatherData(WeatherData data) {
        weatherDataList.remove(data);
        data.setLocation(null);
    }
}
