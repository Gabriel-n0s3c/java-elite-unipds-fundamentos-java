package org.example.server;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.example.database.Database;
import org.example.database.SQLDatabase;
import org.example.model.ItemCardapio;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ServidorItensCardapioComSocketDBSQL {

    private static final Database database = new SQLDatabase();

    public static void main(String[] args) throws Exception {

        Executor executor = Executors.newFixedThreadPool(50);

        try (ServerSocket serverSocket = new ServerSocket(8000)) {
            System.out.println("Subiu servidor!");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                executor.execute(() -> trataRequisicao(clientSocket));
            }
        }
    }


    private static void trataRequisicao(Socket clientSocket) {

        try (clientSocket) {
            InputStream clientIS = clientSocket.getInputStream();

            StringBuilder requestBuilder = new StringBuilder();
            int data;
            do {
                data = clientIS.read();
                requestBuilder.append((char) data);
            } while (clientIS.available() > 0);

            if (requestBuilder.isEmpty()) {
                return;
            }

            String request = requestBuilder.toString();
            System.out.println(request);
            System.out.println("\n\nChegou um novo request");

            String[] requestChunks = request.split("\r?\n\r?\n", 2);
            String requestLineAndHeaders = requestChunks[0];
            String[] requestLineAndHeadersChunks = requestLineAndHeaders.split("\r\n");
            String requestLine = requestLineAndHeadersChunks[0];
            String[] requestLineChunks = requestLine.split(" ");

            if(requestLineChunks.length != 3) {
                return;
            }
            String method = requestLineChunks[0];
            String requestURI = requestLineChunks[1];
            String httpVersion = requestLineChunks[2];

            System.out.println("Method: " + method);
            System.out.println("Request URI: " + requestURI);
            System.out.println("HTTP Version: " + httpVersion);

            Thread.sleep(250);

            OutputStream clientOS = clientSocket.getOutputStream();
            PrintStream clientOut = new PrintStream(clientOS);

            if(requestURI.equals("/itensCardapio.json")) {
                Path path = Path.of("itensCardapio.json");
                String json = Files.readString(path);

                clientOut.println("HTTP/1.1 200 OK");
                clientOut.println("Content-type: application/json; charset=UTF-8");
                clientOut.println();
                clientOut.println(json);
            }else if("GET".equalsIgnoreCase(method) && "/itens-cardapio".equalsIgnoreCase(requestURI)) {

                List<ItemCardapio> listaItensCardapio = database.listaItensCardapio();
                Gson gson = new Gson();
                String json = gson.toJson(listaItensCardapio);

                clientOut.println("HTTP/1.1 200 OK");
                clientOut.println("Content-type: application/json; charset=UTF-8");
                clientOut.println();
                clientOut.println(json);
            }else if("POST".equalsIgnoreCase(method) && "/itens-cardapio".equalsIgnoreCase(requestURI)) {
                String body = requestChunks[1];
                ItemCardapio novoItem = new Gson().fromJson(body, ItemCardapio.class);
                database.adicionaItemCardapio(novoItem);

                clientOut.println("HTTP/1.1 201 Created");
                clientOut.println();

                System.out.println("Produto adicionado com sucesso!");

            } else if ("GET".equalsIgnoreCase(method) && requestURI.matches("/itens-cardapio/\\d+"))
            {

                Long id = Long.parseLong(requestURI.substring("/itens-cardapio/".length()));
                Optional<ItemCardapio> item = database.itemCardapioPorId(id);
                if(item.isPresent() ) {
                    clientOut.println("HTTP/1.1 200 OK");
                    clientOut.println("Content-type: application/json; charset=UTF-8");
                    clientOut.println();
                    clientOut.println(new Gson().toJson(item.get()));

                }else{
                    clientOut.println("HTTP/1.1 404 Not Found");
                    clientOut.println("content-type: text/plain; charset=UTF-8");
                    clientOut.println();
                    clientOut.println("Item não encontrado! ID: "+ id);
                }
            }
            else if ("DELETE".equalsIgnoreCase(method) && requestURI.matches("/itens-cardapio/\\d+"))
            {

                Long id = Long.parseLong(requestURI.substring("/itens-cardapio/".length()));
                boolean sucesso = database.removeItemCardapio(id);
                if(sucesso) {
                    clientOut.println("HTTP/1.1 200 OK");
                    clientOut.println("Content-type: application/json; charset=UTF-8");
                    clientOut.println();
                    clientOut.println("Item removido com sucesso!");

                }else{
                    clientOut.println("HTTP/1.1 500 Server Error");
                    clientOut.println("content-type: text/plain; charset=UTF-8");
                    clientOut.println();
                    clientOut.println("Não foi possível remover o item id: "+ id);
                }
            }else if ("PATCH".equalsIgnoreCase(method) && requestURI.matches("/itens-cardapio/\\d+"))
            {
                String body = requestChunks[1];

                Long id = Long.parseLong(requestURI.substring("/itens-cardapio/".length()));

                JsonObject json = JsonParser.parseString(body).getAsJsonObject();
                BigDecimal novoPreco = json.get("novoPreco").getAsBigDecimal();
                System.out.println(novoPreco);

                boolean sucesso = database.alteraPrecoItemCardapio(id, novoPreco);
                if(sucesso) {
                    clientOut.println("HTTP/1.1 200 OK");
                    clientOut.println("Content-type: application/json; charset=UTF-8");
                    clientOut.println();
                    clientOut.println("Item alterado com sucesso!");

                }else{
                    clientOut.println("HTTP/1.1 500 Server Error");
                    clientOut.println("content-type: text/plain; charset=UTF-8");
                    clientOut.println();
                    clientOut.println("Não foi possível alterar o preço do item id: "+ id);
                }
            }else{
                System.out.println("Recurso não encontrado!");

                clientOut.println("HTTP/1.1 404 Not Found");
                clientOut.println();

            }

        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
