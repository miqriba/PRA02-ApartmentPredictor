package com.example.apartment_predictor.model;

import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
public class Reviewer extends Person {

    private boolean isActive;

    public Reviewer(){}

    public Reviewer(String name, String email, LocalDate birthDate, boolean isActive, boolean isBusiness, String idLegalOwner, LocalDate registrationDate, int qtyDaysAsOwner, boolean isActive1) {
        super(name, email, birthDate, isActive, isBusiness, idLegalOwner, registrationDate, qtyDaysAsOwner);
        this.isActive = isActive1;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "Reviewer{" +
                "isActive=" + isActive +
                "} " + super.toString();
    }
}
