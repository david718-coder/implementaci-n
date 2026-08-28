package com.example;

public class Main {

    public static void main(String[] args) {
        Product p1 = new Product("P123", "Laptop", 1200.0, 50);
        Product p2 = new Product("P456", "Mouse Gamers", 25.0, 100);

        System.out.println("--- Estado Inicial ---");
        System.out.println(p1.toString());
        System.out.println(p2.toString());

        p1.setPrice(1150.0);
        p2.setStock(80);

        System.out.println("\n--- Valores Actualizados con Getters ---");
        System.out.println("Producto 1 - Nuevo Precio: $" + p1.getPrice() + " | Stock actual: " + p1.getStock());
        System.out.println("Producto 2 - Nombre: " + p2.getName() + " | Nuevo Stock: " + p2.getStock());

        System.out.println("\n--- Estado Final ---");
        System.out.println(p1);
        System.out.println(p2);
    }
}