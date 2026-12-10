package io.github.MaxGarcia222;

public class Producto {
    private final String nombre;
    private final int precio;
    private final int stock;

    public Producto(String nombre, int precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() { return nombre; }
    public int getPrecio() { return precio; }
    public int getStock() { return stock; }
}
