package com.backend.api.controller;

import com.backend.api.model.Contact;
import com.backend.api.service.ContactService;
import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ContactController implements HttpHandler {
    private final ContactService contactService = new ContactService();
    private final Gson gson = new Gson();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "http://localhost:4200");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type, Authorization");
        String method = exchange.getRequestMethod();
        try {
            switch (method) {
                case "GET":
                    handleGet(exchange);
                    break;
                case "POST":
                    handlePost(exchange);
                    break;
                case "DELETE":
                    handleDelete(exchange);
                    break;
                case "PUT":
                    handlePut(exchange);
                    break;
                case "OPTIONS":
                    exchange.sendResponseHeaders(204, -1);
                    break;
                default:
                    sendResponse(exchange, "Método no soportado", 405);
            }
        } catch (IllegalArgumentException e) {
            sendResponse(exchange, "{\"error\": \"" + e.getMessage() + "\"}", 400);
        } catch (Exception e) {
            sendResponse(exchange, "{\"error\": \"Error interno del servidor\"}", 500);
        }
    }

    private void handleGet(HttpExchange exchange) throws IOException {
        List<Contact> contacts = contactService.getAllContacts();
        String response = gson.toJson(contacts);
        sendResponse(exchange, response, 200);
    }

    private void handlePost(HttpExchange exchange) throws IOException {
        InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8);
        Contact contactToSave = gson.fromJson(reader, Contact.class);

        Contact savedContact = contactService.addContact(contactToSave);

        String response = gson.toJson(savedContact);
        sendResponse(exchange, response, 201);
    }

    private void handleDelete(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        if (query != null && query.startsWith("id=")) {
            try {
                int id = Integer.parseInt(query.substring(3));
                if (contactService.deleteContact(id)) {
                    sendResponse(exchange, "{\"message\": \"Contacto eliminado exitosamente\"}", 200);
                } else {
                    sendResponse(exchange, "{\"error\": \"Contacto no encontrado\"}", 404);
                }
            } catch (NumberFormatException e) {
                sendResponse(exchange, "{\"error\": \"ID inválido\"}", 400);
            }
        } else {
            sendResponse(exchange, "{\"error\": \"Se requiere el parámetro id\"}", 400);
        }
    }

    private void handlePut(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        if (query != null && query.startsWith("id=")) {
            try {
                int id = Integer.parseInt(query.substring(3));

                InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8);
                Contact updatedData = gson.fromJson(reader, Contact.class);

                if (contactService.updateContact(id, updatedData)) {
                    String response = gson.toJson(updatedData);
                    sendResponse(exchange, response, 200);
                } else {
                    sendResponse(exchange, "{\"error\": \"Contacto no encontrado\"}", 404);
                }
            } catch (NumberFormatException e) {
                sendResponse(exchange, "{\"error\": \"ID inválido\"}", 400);
            }
        } else {
            sendResponse(exchange, "{\"error\": \"Se requiere el parámetro id\"}", 400);
        }
    }

    private void sendResponse(HttpExchange exchange, String response, int statusCode) throws IOException {
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.sendResponseHeaders(statusCode, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }
}