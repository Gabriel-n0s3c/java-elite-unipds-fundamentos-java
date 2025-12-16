package org.example.server;

import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ServidorItensCardapio {
    public static void main(String[] args) throws IOException {
        InetSocketAddress inetSocketAddress = new InetSocketAddress(8000);
        HttpServer httpServer = HttpServer.create(inetSocketAddress, 0);
        httpServer.createContext("/itensCardapio.json", exchange ->
        {
            try {
                Path path = Path.of("itensCardapio.json");
                if (!Files.exists(path)) {
                    exchange.sendResponseHeaders(404, -1);
                    return;
                }

                String json = Files.readString(path, StandardCharsets.UTF_8);
                byte[] response = json.getBytes(StandardCharsets.UTF_8);

                Headers responseHeaders = exchange.getResponseHeaders();
                responseHeaders.add("Content-type", "application/json; charset=UTF-8");
                exchange.sendResponseHeaders(200, response.length);

                try (OutputStream responseBody = exchange.getResponseBody()) {
                    responseBody.write(response);
                }
            } catch (Exception e) {
                e.printStackTrace();
                exchange.sendResponseHeaders(500, -1);
            }
        });
        System.out.println("Subiu servidor HTTP server: localhost:8000");
        httpServer.start();

    }
}
