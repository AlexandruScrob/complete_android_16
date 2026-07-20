package com.mastercoding.lib;

public class Triangle implements Shape {
    private double height;
    private double base;

    public Triangle(double height, double base) {
        this.height = height;
        this.base = base;
    }

    public double calculateArea(){
        return (height*base)/2;
    }

    @Override
    public double calculatePerimeter() {
        return 0;
    }
}
