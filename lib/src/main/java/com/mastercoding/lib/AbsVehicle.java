package com.mastercoding.lib;

// Parent class
public abstract class AbsVehicle {
    int numberOfWheels;

    public AbsVehicle(int numberOfWheels) {
        this.numberOfWheels = numberOfWheels;
    }

    void start(){
        System.out.println("The AbsVehicle Starts");
    }

    void stop(){
        System.out.println("The AbsVehicle Stops");
    }
}
