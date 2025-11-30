package com.example.weather_app.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Meteo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private Double temperature;

    // wilgotność – to pole jest wymagane przez bazę
    private Double humidity;

    private String description;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    public Meteo() {
    }

    public Meteo(LocalDate date,
                 Double temperature,
                 Double humidity,
                 String description,
                 Location location) {
        this.date = date;
        this.temperature = temperature;
        this.humidity = humidity;
        this.description = description;
        this.location = location;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
