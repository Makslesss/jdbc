package com.aukcion.model;

import java.time.LocalDate;

public class Artist {
    private int id;
    private String name;
    private String countryBirth;
    private LocalDate dateBirth;
    private String description;

    public Artist() {
    }

    public Artist(String name, String countryBirth, LocalDate dateBirth, String description) {
        this.name = name;
        this.countryBirth = countryBirth;
        this.dateBirth = dateBirth;
        this.description = description;
    }

    public Artist(int id, String name, String countryBirth, LocalDate dateBirth, String description) {
        this.id = id;
        this.name = name;
        this.countryBirth = countryBirth;
        this.dateBirth = dateBirth;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getCountryBirth() {
        return countryBirth;
    }

    public LocalDate getDateBirth() {
        return dateBirth;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCountryBirth(String countryBirth) {
        this.countryBirth = countryBirth;
    }

    public void setDateBirth(LocalDate dateBirth) {
        this.dateBirth = dateBirth;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Artist{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", countryBirth='" + countryBirth + '\'' +
                ", dateBirth=" + dateBirth +
                ", description='" + description + '\'' +
                '}';
    }
}