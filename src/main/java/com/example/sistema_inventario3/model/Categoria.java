package com.example.sistema_inventario3.model;

public class Categoria implements Identificable{

    private int id_Categoria;
    private String nombre;
    private String descripcion;


    public Categoria(int id_Categoria, String nombre, String descripcion) {
        this.id_Categoria = id_Categoria;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getId_Categoria() {
        return id_Categoria;
    }

    public void setId_Categoria(int id_Categoria) {
        this.id_Categoria = id_Categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public int obtenerId() {
        return id_Categoria;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
