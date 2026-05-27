package com.digitalcatalog.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;" +
                    "databaseName=DigitalCatalogDB;" +
                    "encrypt=true;" +
                    "trustServerCertificate=true;";

    private static final String USER = "catalogo_user";
    private static final String PASSWORD = "Catalogo123*";

    public static Connection getConnection() {
        Connection con = null;

        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa a SQL Server");
        } catch (Exception e) {
            System.out.println("Error en la conexión: " + e.getMessage());
        }

        return con;
    }
}