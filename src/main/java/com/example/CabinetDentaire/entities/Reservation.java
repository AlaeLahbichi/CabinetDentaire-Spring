package com.example.CabinetDentaire.entities;

import java.time.LocalDate;
import java.time.LocalTime;

import com.example.CabinetDentaire.enum1.ReservationE;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id ; 
    @Column(nullable = false)
    private String typeVisite ;
    private String description ;  
    private LocalDate localDate ;
    @Column(nullable = false)
    private LocalTime localTime ;
    @Enumerated(EnumType.STRING)
    private ReservationE status ;
    @ManyToOne
    @JoinColumn(nullable = false )
    @JsonIgnoreProperties({"email","phoneNumber","dateNaissance","adress","password"})
    private User user ;

    public Reservation(){}

    public Reservation(LocalDate localDate, LocalTime localTime, User user) {
        this.localDate = localDate;
        this.localTime = localTime;
        this.user = user;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public LocalDate getLocalDate() {
        return localDate;
    }
    public void setLocalDate(LocalDate localDate) {
        this.localDate = localDate;
    }
    public LocalTime getLocalTime() {
        return localTime;
    }
    public void setLocalTime(LocalTime localTime) {
        this.localTime = localTime;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public String getTypeVisite() {
        return typeVisite;
    }

    public void setTypeVisite(String typeVisite) {
        this.typeVisite = typeVisite;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ReservationE getStatus() {
        return status;
    }

    public void setStatus(ReservationE reserved) {
        this.status = reserved;
    }
}
