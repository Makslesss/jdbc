package com.aukcion.model;

public class Aukcion {

    private int id;
    private int galleryId;

    public Aukcion() {}

    public Aukcion(int id, int galleryId) {
        this.id = id;
        this.galleryId = galleryId;
    }

    public Aukcion(int galleryId) {
        this.galleryId = galleryId;
    }

    public int getId() {
        return id;
    }

    public int getGalleryId() {
        return galleryId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setGalleryId(int galleryId) {
        this.galleryId = galleryId;
    }

    @Override
    public String toString() {
        return "Auction{id=" + id + ", galleryId=" + galleryId + "}";
    }
}