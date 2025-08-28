package com.authservice.authservice.infrastructure.adapter.out.persistence.r2dbc;

import org.springframework.data.annotation.Id;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;

@Table("users")
public class UserEntity implements Persistable<String> {
    @Id
    public String id;
    public String firstName;
    public String lastName;
    public String birthDate;
    public String address;
    public String phone;
    public String email;
    public Double baseSalary;
    public Instant createdAt;

    @Override
    public String toString() {
        return "UserEntity{" +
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

    @Override
    public String getId() {
        return id;
    }

    @Override
    public boolean isNew() {
        return true;
    }
}
