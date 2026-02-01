package com.reto.dao;

import com.reto.config.Conexion;
import com.reto.model.Usuario; // ¡Importante! Nuestro molde nuevo
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;       // Para leer los resultados
import java.sql.Statement;       // Para ejecutar comandos simples
import java.util.ArrayList;      // Para crear listas dinámicas
import java.util.List;           // El tipo de dato Lista


public class MensajeDAO {

    // Este método recibe el dato crudo desde el Servlet
    public boolean guardarMensaje(String datoFront) {

        // --- 🧠 ALGORITMO DE CONCATENACIÓN ---
        // Aquí tomamos lo que el usuario escribió y le agregamos texto extra
        String datoProcesado = "JAVA-SAY: " + datoFront + " [PROCESADO EN BACKEND]";

        // Query SQL para insertar. Fíjate en los signos de interrogación (?)
        String sql = "INSERT INTO usuarios (nombre, correo) VALUES (?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Reemplazamos el primer '?' con nuestro dato procesado
            ps.setString(1, datoProcesado);
            ps.setString(2, "correo@prueba.com"); // Dato fijo por ahora

            // Ejecutamos la inserción
            int filas = ps.executeUpdate();
            return filas > 0; // Si filas > 0, significa que sí se guardó

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    // Este método va a la base de datos, trae todo y lo devuelve en una lista
    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            // El ciclo 'while' recorre cada fila que encontró en la base de datos
            while (rs.next()) {
                // 1. Sacamos los datos de la columna de MySQL
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String correo = rs.getString("correo");

                // 2. Creamos un objeto Usuario con esos datos
                Usuario u = new Usuario(id, nombre, correo);

                // 3. Lo guardamos en la lista
                lista.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista; // Devolvemos la lista llena al Servlet
    }
    // Método para eliminar un usuario por su ID
    public void eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate(); // Ejecuta la orden de borrado

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // 1. Buscar un usuario por ID (Para cargar los datos en el formulario)
    public Usuario buscarPorId(int id) {
        Usuario u = null;
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    u = new Usuario(rs.getInt("id"), rs.getString("nombre"), rs.getString("correo"));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return u;
    }

    // 2. Actualizar los datos de un usuario existente
    public void actualizar(Usuario u) {
        String sql = "UPDATE usuarios SET nombre = ?, correo = ? WHERE id = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setInt(3, u.getId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}

