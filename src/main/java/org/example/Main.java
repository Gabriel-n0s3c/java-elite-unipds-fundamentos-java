package org.example;

import org.example.database.Database;
import org.example.database.InMemoryDatabase;
import org.example.database.SQLDatabase;
import org.example.model.ItemCardapio;

import java.math.BigDecimal;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Database database = new SQLDatabase();

        List<ItemCardapio> listaItensCardapio = database.listaItensCardapio();
        listaItensCardapio.forEach(System.out::println);

        int total = database.totalItensCardapio();
        System.out.println("Total de itens: " + total);

        ItemCardapio tacoDeCarnitas = new ItemCardapio(0l, "Taco de Carnitas", "Tacos recheados com carne terna, ", ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal("12.99"), new BigDecimal("10.99"));
//        database.adicionaItemCardapio(tacoDeCarnitas);
    }
}