package com.mastercoding.lib;

public class BaseCar extends AbsVehicle{
    public BaseCar(int numberOfWheels) {
        super(numberOfWheels);
    }

    @Override
    void start(){
        System.out.println("The BaseCar Starts");
    }

    @Override
    void stop(){
        System.out.println("The BaseCar Stops");
    }
}
