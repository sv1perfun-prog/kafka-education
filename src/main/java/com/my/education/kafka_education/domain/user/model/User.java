package com.my.education.kafka_education.domain.user.model;

import com.my.education.kafka_education.domain.user.enumeration.UserGender;
import com.my.education.kafka_education.domain.user.enumeration.UserRole;

import java.time.Instant;

public class User {

    private long id;
    private String name;
    private short age;
    private UserGender gender;
    private UserRole role;
    private String email;
    private String password;
    private Instant createdAt;
    private Instant updatedAt;

    public User() {
    }

    public User(final String email, final String password) {
        this.gender = UserGender.UNDEFINED;
        this.email = email;
        this.password = password;
    }

    public long getId() {
        return id;
    }

    public void setId(final long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public short getAge() {
        return age;
    }

    public void setAge(final short age) {
        this.age = age;
    }

    public UserGender getGender() {
        return gender;
    }

    public void setGender(final UserGender gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(final String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(final String password) {
        this.password = password;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(final Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}
