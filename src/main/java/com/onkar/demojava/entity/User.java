package com.onkar.demojava.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity                   // This annotation specifies that the class is an entity and is mapped to a database table
@Table(name = "users")    // This annotation specifies the name of the database table to be used for mapping
public class User {

    @Id                   // This annotation specifies the primary key of an entity (like _id)
    @GeneratedValue(strategy = GenerationType.IDENTITY)    // The database fills the id with 1, 2, 3 automatically. That's why there's no setId.
    private Long id;

    private String firstName;
    private String lastName;
    private String email;

    public User() {}   // JPA needs an empty constructor. JPA creates objects with it when it reads rows.

    public User(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public Long getId() {
        return id;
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
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}