package com.example.weather_app.domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String countryName;   // np. "Poland"
    private String countryCode;   // np. "PL"
    private String city;          // np. "Gdańsk"

    // relacja 1..N z Meteo (dwustronna)
    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Meteo> meteoData = new HashSet<>();

    public Location() {
    }

    public Location(String countryName, String countryCode, String city) {
        this.countryName = countryName;
        this.countryCode = countryCode;
        this.city = city;
    }

    public Long getId() {
        return id;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Set<Meteo> getMeteoData() {
        return meteoData;
    }

    public void setMeteoData(Set<Meteo> meteoData) {
        this.meteoData = meteoData;
    }
}
