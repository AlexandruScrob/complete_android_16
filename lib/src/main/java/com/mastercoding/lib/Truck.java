package com.mastercoding.lib;

public class Truck extends Vehicle {
    public Truck(int numberOfWheels) {
        super(numberOfWheels);
    }

    @Override
    void start() {
        System.out.println("The Truck starts");
    }
}
