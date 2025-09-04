// BookedCar.java
package com.mycompany.carwashapp;

public class BookedCar {
    private String model;
    private String color;
    private String numberPlate;
    private String bookingTime;

    public BookedCar(String model, String color, String numberPlate, String bookingTime) {
        this.model = model;
        this.color = color;
        this.numberPlate = numberPlate;
        this.bookingTime = bookingTime;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public String getBookingTime() {
        return bookingTime;
    }
}
