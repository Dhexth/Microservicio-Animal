package com.petrescue.microservicio.animal_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "animals")
public class Animal {
    @Id
    private String id;
    private String name;
    private String type;
    private String breed;
    private String status; // PERDIDO / ENCONTRADO / ADOPCION
    private String location;
    private String distance;
    private String timeAgo;
    private String description;
    private String contactName;
    private String contactPhone;
    private String contactEmail;
    private String color;
    private String size;
    private long createdAt;

    public Animal() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = System.currentTimeMillis();
    }

    // Getters & Setters
    public String getId(){return id;} public void setId(String id){this.id = id;}
    public String getName(){return name;} public void setName(String name){this.name = name;}
    public String getType(){return type;} public void setType(String type){this.type = type;}
    public String getBreed(){return breed;} public void setBreed(String breed){this.breed = breed;}
    public String getStatus(){return status;} public void setStatus(String status){this.status = status;}
    public String getLocation(){return location;} public void setLocation(String location){this.location = location;}
    public String getDistance(){return distance;} public void setDistance(String distance){this.distance = distance;}
    public String getTimeAgo(){return timeAgo;} public void setTimeAgo(String timeAgo){this.timeAgo = timeAgo;}
    public String getDescription(){return description;} public void setDescription(String description){this.description = description;}
    public String getContactName(){return contactName;} public void setContactName(String contactName){this.contactName = contactName;}
    public String getContactPhone(){return contactPhone;} public void setContactPhone(String contactPhone){this.contactPhone = contactPhone;}
    public String getContactEmail(){return contactEmail;} public void setContactEmail(String contactEmail){this.contactEmail = contactEmail;}
    public String getColor(){return color;} public void setColor(String color){this.color = color;}
    public String getSize(){return size;} public void setSize(String size){this.size = size;}
    public long getCreatedAt(){return createdAt;} public void setCreatedAt(long createdAt){this.createdAt = createdAt;}
}
