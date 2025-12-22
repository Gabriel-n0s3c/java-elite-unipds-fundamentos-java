package org.example.client;

import org.example.model.ItemCardapio;

import java.io.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ClienteItensCardapioSerializado {
    static void main() throws IOException, InterruptedException, ClassNotFoundException {

        URI uri = URI.create("http://localhost:8000/itens-cardapio");

        try (HttpClient httpClient = HttpClient.newHttpClient()) {
            HttpRequest httpRequest = HttpRequest
                    .newBuilder(uri)
                    .GET()
                    .header("Accept","application/x-java-serialized-object")
                    .build();
            HttpResponse<byte[]> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofByteArray());

            int statusCode = httpResponse.statusCode();
            byte[] body = httpResponse.body();

            InputStream inputStreamReader = new BufferedInputStream(new ByteArrayInputStream(body));
            ObjectInputStream objectInputStream = new ObjectInputStream(inputStreamReader);


            List<ItemCardapio> lista = (List<ItemCardapio>) objectInputStream.readObject();
            System.out.println(statusCode);
            lista.stream().forEach(System.out::println);
        }
    }
}
