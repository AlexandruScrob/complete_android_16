package com.mastercoding.lib;

public class Car {
    // states
    private int year;
    private int speed;

    // Constructor
    public Car(int year, int speed) {
        this.year = year;
        this.speed = speed;
    }

    // Getters & Setters
    // Alt + INS
    public int getYear() {
        return year;
    }

    public int getSpeed() {
        return speed;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    // Methods
    public void accelerate() {
        speed += 10;
        System.out.println("Speed after accelerate " + speed);
    }

    public void brake() {
        speed -=5;
        System.out.println("Speed after brake " + speed);
    }
}
