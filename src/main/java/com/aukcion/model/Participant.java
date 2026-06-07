package com.aukcion.model;

public class Participant {

    private int id;

    public Participant() {}

    public Participant(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Participant{id=" + id + "}";
    }
}