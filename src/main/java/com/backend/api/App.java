package com.backend.api;

import com.backend.api.controller.ContactController;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class App {
    public static void main(String[] args) throws IOException {
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/contacts", new ContactController());
        server.setExecutor(null);
        System.out.println("Servidor corriendo en el puerto " + port);
        server.start();
    }
}
