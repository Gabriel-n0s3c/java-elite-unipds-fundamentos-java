package org.example.client;

import org.example.model.ItemCardapio;

import java.io.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ClienteItensCardapio {
    static void main() throws IOException, InterruptedException, ClassNotFoundException {

        URI uri = URI.create("http://localhost:8000/itens-cardapio");

        try (HttpClient httpClient = HttpClient.newHttpClient()) {
            HttpRequest httpRequest = HttpRequest
                    .newBuilder(uri)
                    .GET()
                    .build();
            HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            int statusCode = httpResponse.statusCode();
            String body = httpResponse.body();

            System.out.println(statusCode);
            System.out.println(body);
        }
    }
}
