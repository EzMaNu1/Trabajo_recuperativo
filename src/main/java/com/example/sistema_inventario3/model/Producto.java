package com.example.sistema_inventario3.model;

public abstract class Producto implements Identificable {

    private int idProducto;
    private String nombre;
    private double precio;
    private int stock;
    private Categoria categoria;

    public Producto(int idProducto, String nombre, double precio, int stock, Categoria categoria) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public abstract   String obtenerTipo();

    public abstract  double calcularValorInventario();

    @Override
    public int obtenerId() {
        return idProducto;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
