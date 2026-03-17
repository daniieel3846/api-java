package com.backend.api.service;

import com.backend.api.model.Contact;
import com.backend.api.repository.ContactRepository;

import java.util.List;

public class ContactService {
    private final ContactRepository repository = new ContactRepository();

    public Contact addContact(Contact contact) throws IllegalArgumentException {
        if (isInvalid(contact.getName()) || isInvalid(contact.getLastName()) || isInvalid(contact.getEmail())) {
            throw new IllegalArgumentException("Nombre, apellido y email son obligatorios.");
        }
        return repository.save(contact);
    }
    public boolean updateContact(int id, Contact updatedData) throws IllegalArgumentException {
        if (isInvalid(updatedData.getName()) || isInvalid(updatedData.getLastName()) || isInvalid(updatedData.getEmail())) {
            throw new IllegalArgumentException("Nombre, apellido y email son obligatorios para actualizar.");
        }
        return repository.update(id, updatedData);
    }
    public List<Contact> getAllContacts() {
        return repository.findAll();
    }

    public boolean deleteContact(int id) {
        return repository.delete(id);
    }

    private boolean isInvalid(String value) {
        return value == null || value.trim().isEmpty();
    }
}