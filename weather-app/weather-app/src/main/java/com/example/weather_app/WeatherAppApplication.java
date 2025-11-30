package com.example.weather_app;

import com.example.weather_app.domain.Location;
import com.example.weather_app.domain.Meteo;
import com.example.weather_app.repository.LocationRepository;
import com.example.weather_app.repository.MeteoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class WeatherAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(WeatherAppApplication.class, args);
	}

	// opcjonalnie – wrzucamy trochę danych testowych do bazy
	@Bean
	CommandLineRunner initData(LocationRepository locationRepo, MeteoRepository meteoRepo) {
		return args -> {
			if (locationRepo.count() == 0) {
				Location gda = new Location("Poland", "PL", "Gdańsk");
				Location war = new Location("Poland", "PL", "Warszawa");
				locationRepo.save(gda);
				locationRepo.save(war);

				meteoRepo.save(new Meteo(LocalDate.now().minusDays(1), 5.0, 80.0, "rainy", gda));
				meteoRepo.save(new Meteo(LocalDate.now(), 7.5, 60.0, "cloudy", gda));
				meteoRepo.save(new Meteo(LocalDate.now(), 10.0, 50.0, "sunny", war));

			}
		};
	}
}
