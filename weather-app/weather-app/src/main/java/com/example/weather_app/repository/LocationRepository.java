package com.example.weather_app.repository;

import com.example.weather_app.domain.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

@RepositoryRestResource(path = "locations", collectionResourceRel = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {

    // wyszukiwanie lokalizacji po nazwie kraju (np. "Poland")
    Page<Location> findByCountryNameIgnoreCase(String countryName, Pageable pageable);

    // wyszukiwanie lokalizacji po kodzie kraju (np. "PL")
    Page<Location> findByCountryCodeIgnoreCase(String countryCode, Pageable pageable);

    // pojedyncza lokalizacja po nazwie miasta
    Optional<Location> findByCityIgnoreCase(String city);
}
