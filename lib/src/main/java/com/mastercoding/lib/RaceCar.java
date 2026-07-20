package com.mastercoding.lib;

public class RaceCar extends Vehicle{

    String carModel;
    public RaceCar(int numberOfWheels, String carModel) {
        super(numberOfWheels);
        this.carModel = carModel;
    }

    void honk() {
        System.out.println("Honk!");
    }

    @Override
    void start() {
        System.out.println("The Car Starts");
    }
}
