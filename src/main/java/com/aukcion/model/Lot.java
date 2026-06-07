package com.aukcion.model;

import java.math.BigDecimal;

public class Lot {

    private int id;
    private BigDecimal startPrice;
    private BigDecimal currentPrice;
    private String status;
    private int auctionId;
    private int artworkId;
    private Integer winnerId;

    public Lot() {
    }

    public Lot(BigDecimal startPrice,
               BigDecimal currentPrice,
               String status,
               int auctionId,
               int artworkId,
               Integer winnerId) {

        this.startPrice = startPrice;
        this.currentPrice = currentPrice;
        this.status = status;
        this.auctionId = auctionId;
        this.artworkId = artworkId;
        this.winnerId = winnerId;
    }

    public Lot(int id,
               BigDecimal startPrice,
               BigDecimal currentPrice,
               String status,
               int auctionId,
               int artworkId,
               Integer winnerId) {

        this.id = id;
        this.startPrice = startPrice;
        this.currentPrice = currentPrice;
        this.status = status;
        this.auctionId = auctionId;
        this.artworkId = artworkId;
        this.winnerId = winnerId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public BigDecimal getStartPrice() { return startPrice; }
    public void setStartPrice(BigDecimal startPrice) { this.startPrice = startPrice; }

    public BigDecimal getCurrentPrice() { return currentPrice; }
    public void setCurrentPrice(BigDecimal currentPrice) { this.currentPrice = currentPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getAuctionId() { return auctionId; }
    public void setAuctionId(int auctionId) { this.auctionId = auctionId; }

    public int getArtworkId() { return artworkId; }
    public void setArtworkId(int artworkId) { this.artworkId = artworkId; }

    public Integer getWinnerId() { return winnerId; }
    public void setWinnerId(Integer winnerId) { this.winnerId = winnerId; }

    @Override
    public String toString() {
        return "Lot{" +
                "id=" + id +
                ", startPrice=" + startPrice +
                ", currentPrice=" + currentPrice +
                ", status='" + status + '\'' +
                ", auctionId=" + auctionId +
                ", artworkId=" + artworkId +
                ", winnerId=" + winnerId +
                '}';
    }
}