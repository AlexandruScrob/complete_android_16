package com.mastercoding.lib;

public class IntCar implements VehicleInterface{

    @Override
    public void startEngine() {
        System.out.println("Start Engine IntCar");
    }

    @Override
    public void stopEngine() {
        System.out.println("Stop Engine IntCar");
    }

    @Override
    public void accelerate() {
        System.out.println("Accelerate IntCar");
    }

    @Override
    public void brake() {
        System.out.println("Brake IntCar");
    }
}
