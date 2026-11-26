package com.proyecto.models;

public class Product {
    private int id;
    private String name;
    private double precio;
    private int cantidad;

    public Product(int id, String name, double precio, int cantidad){
        this.id = id;
        this.name = name;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public Product(String name, double precio, int cantidad){
        this.name = name;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public int getId(){
        return this.id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getPrice(){
        return this.precio;
    }

    public void setPrice(double precio){
        this.precio = precio;
    }

    public int getQuantity(){
        return this.cantidad;
    }

    public void setQuantity(int cantidad){
        this.cantidad = cantidad;
    }
}
