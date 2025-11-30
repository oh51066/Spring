package com.example.weather_app.repository;

import com.example.weather_app.domain.Location;
import com.example.weather_app.domain.Meteo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@RepositoryRestResource(path = "meteo", collectionResourceRel = "meteo")
public interface MeteoRepository extends JpaRepository<Meteo, Long> {

    // nowsze lub równe dacie + konkretna lokalizacja
    Page<Meteo> findByDateGreaterThanEqualAndLocation(
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            Location location,
            Pageable pageable
    );

    // pomocniczo – wszystkie meteo dla lokalizacji (też stronicowane)
    Page<Meteo> findByLocation(Location location, Pageable pageable);
}
