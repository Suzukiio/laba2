package com.example.laba22;

public class Warehouse {
    private String name;
    private int quantity;

    public Warehouse(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName(){

        return name;
    }

    public int getQuantity(){

        return quantity;
    }

    public void setname(String name){

        this.name=name;
    }

    public void setQuantity(int quantity){

        this.quantity=quantity;
    }



}
