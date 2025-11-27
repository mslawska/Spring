package com.example.demo.weather;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class WeatherData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double temperature;
    private Double humidity;

    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "location_id")

    private Location location;

    public WeatherData() {
    }

    public WeatherData(Double temperature, Double humidity, LocalDate date) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.date = date;
    }

  

    public Long getId() {
        return id;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getHumidity() {
        return humidity;
    }

    public void setHumidity(Double humidity) {
        this.humidity = humidity;
    }

    public LocalDate getDate() {       
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
