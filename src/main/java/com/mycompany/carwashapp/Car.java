package com.mycompany.carwashapp;


public class Car {
    private String model;
    private String color;
    private String numberPlate;

    // Constructor
    public Car(String model, String color, String numberPlate) {
        this.model = model;
        this.color = color;
        this.numberPlate = numberPlate;
    }

    // Getters (information hiding with private fields)
    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public String getNumberPlate() {
        return numberPlate;
    }
}