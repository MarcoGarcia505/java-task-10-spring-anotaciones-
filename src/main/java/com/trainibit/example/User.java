package com.trainibit.example;

import org.springframework.beans.factory.annotation.Value;

import java.util.Date;

public class User {
    @Value("Juan")
    private String name;
    @Value("Herrera")
    private String lastName;
    @Value("2000/05/20")
    private Date birthDate;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }
}
