package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transport")
public class Transport 
{
    @Id
    private int transportId;  // manually provided

    private String name;
    private String date;
    private String status;
    private String type;   // extra attribute
    private double cost;  // extra attribute

    // Constructors
    public Transport() {}

    public Transport(int transportId, String name, String date, String status, String type, double cost) {
        this.transportId = transportId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.type = type;
        this.cost = cost;
    }

    // Getters & Setters
    public int getTransportId() {
        return transportId;
    }

    public void setTransportId(int transportId) {
        this.transportId = transportId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }
}