package com.aukcion.model;

import java.math.BigDecimal;

public class Artwork {

    private int id;
    private String name;
    private String artworkType;
    private String technic;
    private String sizeArtwork;
    private BigDecimal insuranceCost;
    private int artistId;

    public Artwork() {
    }

    public Artwork(String name,
                   String artworkType,
                   String technic,
                   String sizeArtwork,
                   BigDecimal insuranceCost,
                   int artistId) {

        this.name = name;
        this.artworkType = artworkType;
        this.technic = technic;
        this.sizeArtwork = sizeArtwork;
        this.insuranceCost = insuranceCost;
        this.artistId = artistId;
    }

    public Artwork(int id,
                   String name,
                   String artworkType,
                   String technic,
                   String sizeArtwork,
                   BigDecimal insuranceCost,
                   int artistId) {

        this.id = id;
        this.name = name;
        this.artworkType = artworkType;
        this.technic = technic;
        this.sizeArtwork = sizeArtwork;
        this.insuranceCost = insuranceCost;
        this.artistId = artistId;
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

    public String getArtworkType() {
        return artworkType;
    }

    public String getTechnic() {
        return technic;
    }

    public String getSizeArtwork() {
        return sizeArtwork;
    }

    public BigDecimal getInsuranceCost() {
        return insuranceCost;
    }

    public int getArtistId() {
        return artistId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setArtworkType(String artworkType) {
        this.artworkType = artworkType;
    }

    public void setTechnic(String technic) {
        this.technic = technic;
    }

    public void setSizeArtwork(String sizeArtwork) {
        this.sizeArtwork = sizeArtwork;
    }

    public void setInsuranceCost(BigDecimal insuranceCost) {
        this.insuranceCost = insuranceCost;
    }

    public void setArtistId(int artistId) {
        this.artistId = artistId;
    }

    @Override
    public String toString() {
        return "Artwork{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", artworkType='" + artworkType + '\'' +
                ", technic='" + technic + '\'' +
                ", sizeArtwork='" + sizeArtwork + '\'' +
                ", insuranceCost=" + insuranceCost +
                ", artistId=" + artistId +
                '}';
    }
}