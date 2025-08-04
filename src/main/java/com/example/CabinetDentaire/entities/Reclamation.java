package com.example.CabinetDentaire.entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.example.CabinetDentaire.enum1.ReclamationE;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Reclamation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id ;
    private String email ; 
    private String firstName ;
    private String lastName ; 
    private String objet ; 
    private String message ; 
    private ReclamationE status;
    @Column(updatable = false)
    @CreationTimestamp
    private LocalDateTime dateCreation;

    public Reclamation(){}
    
    public Reclamation(String email, String firstName, String lastName, String objet, String message , ReclamationE status) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.objet = objet;
        this.message = message;
        this.status = status ; 
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getObjet() {
        return objet;
    }

    public void setObjet(String objet) {
        this.objet = objet;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public ReclamationE getStatus() {
        return status;
    }

    public void setStatus(ReclamationE status) {
        this.status = status;
    }
}
