package com.example.cinemabooking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String roomNumber;

    private Integer totalSeats = 100;

    private String type; // VIP, STANDARD, 3D

    private boolean active = true;

    private Integer cleaningTimeMinutes = 30;

    public Room() {
    }

    public Room(String roomNumber, Integer totalSeats, String type) {
        this.roomNumber = roomNumber;
        this.totalSeats = totalSeats;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public Integer getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(Integer totalSeats) {
        this.totalSeats = totalSeats;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Integer getCleaningTimeMinutes() {
        return cleaningTimeMinutes;
    }

    public void setCleaningTimeMinutes(Integer cleaningTimeMinutes) {
        this.cleaningTimeMinutes = cleaningTimeMinutes;
    }
}

