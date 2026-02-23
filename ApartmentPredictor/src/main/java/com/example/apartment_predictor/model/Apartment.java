package com.example.apartment_predictor.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
public class Apartment {

    @Id
    protected String id;
    private Long rentPrice;
    private Long sellPrice;
    protected Integer area;
    protected Integer bedrooms;
    private Integer bathrooms;
    private String airConditioning;
    private String prefArea;
    private String furnishingStatus;

    @OneToMany(mappedBy = "apartment",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private List<Review> reviews = new ArrayList<>();

    @ManyToMany(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    @JoinTable(
            name = "APARTMENT_SCHOOL_JOIN_TABLE",
            joinColumns = @JoinColumn(name = "apartment_id"),
            inverseJoinColumns = @JoinColumn(name = "school_id")
    )
    private List<School> schools = new ArrayList<>();

    // Default constructor
    public Apartment() {
        this.id = UUID.randomUUID().toString();
    }

    // Constructor with all fields


    public Apartment(String id, Long rentPrice, Long sellPrice, Integer area, Integer bedrooms, Integer bathrooms, String airConditioning, String prefArea, String furnishingStatus, List<Review> reviews, List<School> schools) {
        this.id = UUID.randomUUID().toString();
        this.rentPrice = rentPrice;
        this.sellPrice = sellPrice;
        this.area = area;
        this.bedrooms = bedrooms;
        this.bathrooms = bathrooms;
        this.airConditioning = airConditioning;
        this.prefArea = prefArea;
        this.furnishingStatus = furnishingStatus;
        this.reviews = reviews;
        this.schools = schools;
    }

    public double calculatePrice() {
        double basePrice = area * 120 + (bedrooms * 8000);
        return basePrice * (1 + (area * 0.04));
    }

    // helpers

    public void addReview(Review review) {
        reviews.add(review);
        review.setApartment(this);
    }

    public void removeReview(Review review) {
        reviews.remove(review);
        review.setApartment(null);
    }

    public Long getRentPrice() {
        return rentPrice;
    }

    public void setRentPrice(Long rentPrice) {
        this.rentPrice = rentPrice;
    }

    public Long getSellPrice() {
        return sellPrice;
    }

    public void setSellPrice(Long sellPrice) {
        this.sellPrice = sellPrice;
    }

    public Integer getArea() {
        return area;
    }

    public void setArea(Integer area) {
        this.area = area;
    }

    public Integer getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(Integer bedrooms) {
        this.bedrooms = bedrooms;
    }

    public Integer getBathrooms() {
        return bathrooms;
    }

    public void setBathrooms(Integer bathrooms) {
        this.bathrooms = bathrooms;
    }

    public String getAirConditioning() {
        return airConditioning;
    }

    public void setAirConditioning(String airConditioning) {
        this.airConditioning = airConditioning;
    }

    public String getPrefArea() {
        return prefArea;
    }

    public void setPrefArea(String prefArea) {
        this.prefArea = prefArea;
    }

    public String getFurnishingStatus() {
        return furnishingStatus;
    }

    public void setFurnishingStatus(String furnishingStatus) {
        this.furnishingStatus = furnishingStatus;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public List<School> getSchools() {
        return schools;
    }

    public void setSchools(List<School> schools) {
        this.schools = schools;
    }

    @Override
    public String toString() {
        return "Apartment{" +
                "id='" + id + '\'' +
                ", rentPrice=" + rentPrice +
                ", sellPrice=" + sellPrice +
                ", area=" + area +
                ", bedrooms=" + bedrooms +
                ", bathrooms=" + bathrooms +
                ", airConditioning='" + airConditioning + '\'' +
                ", prefArea='" + prefArea + '\'' +
                ", furnishingStatus='" + furnishingStatus + '\'' +
                ", reviews=" + reviews +
                ", schools=" + schools +
                '}';
    }
}
