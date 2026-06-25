package com.mycompany.DungeonMaster.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexao {

    private static final String URL  = "jdbc:postgresql://localhost:5432/dungeonmaster";
    private static final String USER = "postgres";
    private static final String PASS = "postgresql";

    private Conexao() {}

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /** Fecha silenciosamente — use em finally ou try-with-resources */
    public static void fechar(Connection conn) {
        if (conn != null) {
            try { conn.close(); } catch (SQLException ignored) {}
        }
    }
}
