package com.boockingpkg.booking_mng;

import java.time.LocalDate;

public class Booking {
    private String nomClient;
    private String numTelephone;
    private String email;
    private int numChanmbre;
    private String description;
    private LocalDate dateDeReservation;

    public Booking() {
    }

    public Booking(String nomClient, String numTelephone, String email, int numChanmbre, String description, LocalDate dateDeReservation) {
        this.nomClient = nomClient;
        this.numTelephone = numTelephone;
        this.email = email;
        this.numChanmbre = numChanmbre;
        this.description = description;
        this.dateDeReservation = dateDeReservation;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getNumTelephone() {
        return numTelephone;
    }

    public void setNumTelephone(String numTelephone) {
        this.numTelephone = numTelephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getNumChanmbre() {
        return numChanmbre;
    }

    public void setNumChanmbre(int numChanmbre) {
        this.numChanmbre = numChanmbre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDateDeReservation() {
        return dateDeReservation;
    }

    public void setDateDeReservation(LocalDate dateDeReservation) {
        this.dateDeReservation = dateDeReservation;
    }
}
