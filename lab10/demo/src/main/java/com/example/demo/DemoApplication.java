package com.example.demo;

import com.example.demo.weather.Location;
import com.example.demo.weather.WeatherData;
import com.example.demo.weather.repo.LocationRepository;
import com.example.demo.weather.repo.WeatherDataRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(LocationRepository locationRepo,
                               WeatherDataRepository weatherRepo) {
        return args -> {
            
            if (locationRepo.count() == 0) {

                Location warsaw = new Location("Warsaw", "Poland");
                Location krakow = new Location("Krakow", "Poland");
                Location berlin = new Location("Berlin", "Germany");

                locationRepo.save(warsaw);
                locationRepo.save(krakow);
                locationRepo.save(berlin);

                
                WeatherData w1 = new WeatherData(5.5, 75.0, LocalDate.of(2024, 1, 1));
                WeatherData w2 = new WeatherData(2.0, 80.0, LocalDate.of(2024, 1, 2));
                WeatherData w3 = new WeatherData(10.2, 60.0, LocalDate.of(2024, 3, 10));

                w1.setLocation(warsaw);
                w2.setLocation(warsaw);
                w3.setLocation(berlin);

                weatherRepo.save(w1);
                weatherRepo.save(w2);
                weatherRepo.save(w3);

                System.out.println("=== Sample data inserted ===");
            }
        };
    }
}
