package com.aukcion.model;

import java.time.LocalDate;

public class Exhibition {

    private int id;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private int galleryId;

    public Exhibition() {}

    public Exhibition(int id, String name, LocalDate startDate, LocalDate endDate, int galleryId) {
        this.id = id;
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.galleryId = galleryId;
    }

    public Exhibition(String name, LocalDate startDate, LocalDate endDate, int galleryId) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.galleryId = galleryId;
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public LocalDate getStartDate() { return startDate; }

    public LocalDate getEndDate() { return endDate; }

    public int getGalleryId() { return galleryId; }

    public void setId(int id) { this.id = id; }

    @Override
    public String toString() {
        return "Exhibition{id=" + id + ", name='" + name + "'}";
    }
}