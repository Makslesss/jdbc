package com.aukcion.model;

import java.time.LocalDate;

public class Logistics {

    private int id;
    private String sender;
    private String receiver;
    private LocalDate sendingDate;
    private LocalDate gotDate;
    private String status;
    private int artworkId;

    public Logistics() {
    }

    public Logistics(String sender,
                     String receiver,
                     LocalDate sendingDate,
                     LocalDate gotDate,
                     String status,
                     int artworkId) {
        this.sender = sender;
        this.receiver = receiver;
        this.sendingDate = sendingDate;
        this.gotDate = gotDate;
        this.status = status;
        this.artworkId = artworkId;
    }

    public Logistics(int id,
                     String sender,
                     String receiver,
                     LocalDate sendingDate,
                     LocalDate gotDate,
                     String status,
                     int artworkId) {
        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.sendingDate = sendingDate;
        this.gotDate = gotDate;
        this.status = status;
        this.artworkId = artworkId;
    }

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getSender() { return sender; }

    public String getReceiver() { return receiver; }

    public LocalDate getSendingDate() { return sendingDate; }

    public LocalDate getGotDate() { return gotDate; }

    public String getStatus() { return status; }

    public int getArtworkId() { return artworkId; }

    public void setSender(String sender) { this.sender = sender; }

    public void setReceiver(String receiver) { this.receiver = receiver; }

    public void setSendingDate(LocalDate sendingDate) { this.sendingDate = sendingDate; }

    public void setGotDate(LocalDate gotDate) { this.gotDate = gotDate; }

    public void setStatus(String status) { this.status = status; }

    public void setArtworkId(int artworkId) { this.artworkId = artworkId; }

    @Override
    public String toString() {
        return "Logistics{" +
                "id=" + id +
                ", sender='" + sender + '\'' +
                ", receiver='" + receiver + '\'' +
                ", sendingDate=" + sendingDate +
                ", gotDate=" + gotDate +
                ", status='" + status + '\'' +
                ", artworkId=" + artworkId +
                '}';
    }
}