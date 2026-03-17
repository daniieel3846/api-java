package com.backend.api.model;

import java.util.List;

public class Contact {
    private int id;
    private String name;
    private String lastName;
    private String email;
    private List<String> phones;

    public Contact(int id, String name, String lastName, String email, List<String> phones) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.phones = phones;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getPhones() {
        return phones;
    }

    public void setPhones(List<String> phones) {
        this.phones = phones;
    }
}
