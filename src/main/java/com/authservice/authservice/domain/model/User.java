package com.authservice.authservice.domain.model;

import java.time.Instant;

public class User {
    private final String id;
    private final String firstName;
    private final String lastName;
    private final String birthDate;
    private final String address;
    private final String phone;
    private final String email;
    private final Double baseSalary;
    private final Instant createdAt;

    public User(String id, String firstName, String lastName, String birthdate,
                String address, String phone, String email,
                Double baseSalary, Instant createdAt) {
        System.out.println("Creando objeto");
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthdate;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.baseSalary = baseSalary;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getBirthDate() { return birthDate; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public Double getBaseSalary() { return baseSalary; }
    public Instant getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", birthdate='" + birthDate + '\'' +
                ", address='" + address + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", baseSalary=" + baseSalary +
                ", createdAt=" + createdAt +
                '}';
    }
}
