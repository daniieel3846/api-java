package com.backend.api.repository;

import com.backend.api.model.Contact;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ContactRepository {
    private final Map<Integer, Contact> database = new ConcurrentHashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public Contact save(Contact contact) {
        if (contact.getId() == 0) {
            contact.setId(idGenerator.getAndIncrement());
        }
        database.put(contact.getId(), contact);
        return contact;
    }

    public boolean update(int id, Contact updatedContact) {
        if (database.containsKey(id)) {
            updatedContact.setId(id);
            database.put(id, updatedContact);
            return true;
        }
        return false;
    }

    public List<Contact> findAll() {
        return new ArrayList<>(database.values());
    }

    public boolean delete(int id) {
        return database.remove(id) != null;
    }
}