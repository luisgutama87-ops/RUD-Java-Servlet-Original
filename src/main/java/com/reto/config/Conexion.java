package com.reto.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    public static Connection conectar() {
        Connection con = null;
        // 🧠 APRENDIZAJE: Aquí definimos la ruta exacta.
        // "jdbc:mysql" es el protocolo. "localhost" es tu PC. "3307" es tu puerto especial.
        String url = "jdbc:mysql://localhost:3307/db_practica?useSSL=false&serverTimezone=UTC";
        String user = "root";   // Tu usuario de XAMPP
        String pass = "";       // Tu contraseña (vacía por defecto)

        try {
            // Cargamos el Driver que Maven descargó
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ ¡Conexión Exitosa al puerto 3307!");
        } catch (Exception e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
        }
        return con;
    }
}
