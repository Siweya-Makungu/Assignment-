// BookingSlip.java
package com.mycompany.carwashapp;

public class BookingSlip {
    private BookedCar car;

    public BookingSlip(BookedCar car) {
        this.car = car;
    }

    public void printSlip() {
        System.out.println("\n====== Booking Slip ======");
        System.out.println("Car Model      : " + car.getModel());
        System.out.println("Car Color      : " + car.getColor());
        System.out.println("Number Plate   : " + car.getNumberPlate());
        System.out.println("Booking Time   : " + car.getBookingTime());
        System.out.println("===========================\n");
    }
}


