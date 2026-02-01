package com.reto.model;

public class Usuario {
    // Estos atributos deben coincidir con tus columnas en MySQL
    private int id;
    private String nombre;
    private String correo;

    // Constructor vacío (Necesario para buenas prácticas)
    public Usuario() {
    }

    // Constructor con todos los datos (Para crear objetos rápido)
    public Usuario(int id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    // Getters y Setters (Para leer y escribir los datos)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
