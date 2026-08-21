package com.smart.tourism.model;

import jakarta.persistence.*;

@Entity
@Table(name = "restaurants")
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private String location;
    private String contact;
    private String cuisineType;
    private Double rating;

    public Restaurant() {
    }

    public Restaurant(String name, String description, String location, String contact, String cuisineType, Double rating) {
        this.name = name;
        this.description = description;
        this.location = location;
        this.contact = contact;
        this.cuisineType = cuisineType;
        this.rating = rating;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getCuisineType() { return cuisineType; }
    public void setCuisineType(String cuisineType) { this.cuisineType = cuisineType; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

}