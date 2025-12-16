package org.example.factory;

import org.example.database.Database;

import java.io.Closeable;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnectionFactory {

        private static final String URL = "jdbc:mysql://localhost:3306/cardapio";
        private static final String USER = "root";
        private static final String PASSWORD = "senha123";

        private DatabaseConnectionFactory() {
        }

        public static Connection getConnection() {
            try {
                return DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (SQLException e) {
                throw new RuntimeException("Erro ao conectar ao banco", e);
            }
        }
    }
