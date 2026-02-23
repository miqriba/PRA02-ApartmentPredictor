package com.example.apartment_predictor.model;

import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
public class Owner extends Person {

    private boolean isBusiness;

    public Owner() {}

    public Owner(String name, String email, LocalDate birthDate, boolean isActive, boolean isBusiness, String idLegalOwner, LocalDate registrationDate, int qtyDaysAsOwner, boolean isBusiness1) {
        super(name, email, birthDate, isActive, isBusiness, idLegalOwner, registrationDate, qtyDaysAsOwner);
        this.isBusiness = isBusiness1;
    }

    public boolean isBusiness() {
        return isBusiness;
    }

    public void setBusiness(boolean business) {
        isBusiness = business;
    }

    // TODO: Find a way to automate inline super fields in IntelliJ that isn't manual
    @Override
    public String toString() {
        return "Owner{" +
                "isBusiness=" + isBusiness +
                "} " + super.toString();
    }
}