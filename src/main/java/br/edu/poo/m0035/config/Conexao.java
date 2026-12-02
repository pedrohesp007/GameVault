package br.edu.poo.m0035.config;

import io.github.cdimascio.dotenv.Dotenv;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final Dotenv dotenv = Dotenv.load();

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(
                dotenv.get("DB_URL"),
                dotenv.get("DB_USER"),
                dotenv.get("DB_PASSWORD")
        );
    }

    public static void main(String[] args) {
        try (Connection conexao = conectar()) {
            System.out.println("Conexao com o MySQL realizada com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
    }
}