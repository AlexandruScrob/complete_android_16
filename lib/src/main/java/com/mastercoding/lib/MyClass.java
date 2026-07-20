package com.mastercoding.lib;

public class MyClass {
    public static void main(String[] args) {
        System.out.print("Hello");

        int age = 25;
        age = 30;

        System.out.print("My age: " + age);

        // byte: -128 --> 127
        byte x = 100;

        // short: -32,768 --> 32,767
        short y = 7777;

        // int: -2,147,483,648 --> 2,147,483,647
        int z = 88776655;

        // long: 9,223,372,036,854,775,808 --> 9,223,372,036,854,775,807
        // add "l" or "L" at the end of the number
        long w = 1122334455667788L;

        // float: you should add "F" or "f" at the end of the number
        float pi = 3.14F;

        //double: store decimal numbers with higher precision
        double pi2 = 3.14159;

        // boolean: true or false
        boolean isRaining = false;

        // char: hold only one single number, symbol or letter
        char myChar = 'A';
        char myNumber = '7';
        char mySymbol = '$';
        char newLine = '\n';

        // Type casting: is the process of converting
        //  a value from one data type to another.

        // Implicit type casting
        int numInt = 10;
        double numDouble = numInt; // 10.0

        // Explicit type casting
        double pi3 = 3.14;
        int numPI = (int) pi; // 3

        // Type casting between Different Data Types:
        int myInt = 5;
        char myChar2 = (char) ( numInt + 'A');

        System.out.println(myChar2);

        // Arithmetic Operators + - * / %
        System.out.println(1+2);
        System.out.println(10/2);
        System.out.println(10%3);

        // Comparison operators: == != < > >= <=
        int xx = 10;
        System.out.println(xx == 9);
        System.out.println(xx != 9);

        // Logical Operators: && || !
        boolean isSunny = true;
        boolean needUmbrella = false;

        boolean shouldGoOutside = isSunny && needUmbrella;

        // Creating + Printing strings:
        String sayHello = "Hello bro";
        System.out.println(sayHello);
        System.out.println(sayHello);
        System.out.println(sayHello + " Concat");

        // String length:
        int length = sayHello.length();
        System.out.println(length);

        // if-else statement
        int age2 = 15;
        if (age2 >= 18) {
            System.out.println("Adult");
        } else if (age2 >= 60) {
            System.out.println("Old");
        }
        else {
            System.out.println("Child");
        }

        // Switch Statement
        int dayOfWeek = 3;

        switch (dayOfWeek){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            default:
                System.out.println("Unknown");
                break;
        }

        int number =1;
        while(number <=5) {
            System.out.println(number);
            number++;
        }


        for(int i =0; i<=10; i++)
        {
            if (i == 5) {
                continue;
            }

            if (i == 7) {
                break;
            }
            System.out.println(i);
        }


        int[] numbersArray = new int[3];
        numbersArray[0] = 10;
        numbersArray[1] = 20;
        numbersArray[2] = 30;

        System.out.println("Element at index 0: " + numbersArray[0]);

        // for-each
        for(int num : numbersArray){
            System.out.println(num);
        }

        int[][] myMatrix = new int[2][2];

        myMatrix[0][0] = 1;
        myMatrix[0][1] = 2;
        myMatrix[1][0] = 3;
        myMatrix[1][1] = 4;

        int[][] myMatrix2 = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        // Types of methods:
            // User-defined
            // Standard library methods

        sayHello();
        System.out.println(addNumbers());
        System.out.println(addNumbers2(10,20));
        System.out.println(addNumbers2(10.0,20.1));

        // Classes
//        Car redCar = new Car();
//        redCar.speed = 180;
//        redCar.year = 2023;
//        Car redCar = new Car(100, 2023);
//        redCar.accelerate();
//        redCar.brake();

        RaceCar myCar2 = new RaceCar(4,"BMW");
        myCar2.start();
        myCar2.honk();

        // Polymorphism
        Vehicle v1 = new RaceCar(4, "BMW");
        Vehicle v2 = new Truck(6);

        v1.start();
        v2.start();

        AbsVehicle v3 = new BaseCar(4);
        v3.stop();

        IntCar v4 = new IntCar();
        v4.startEngine();


        // Abstraction Example
        Circle c = new Circle(5.0);
        Rectangle r = new Rectangle(4.0, 6.0);

        System.out.println("Circle Area: "+c.calculateArea());
        System.out.println("Circle Perimeter: "+c.calculatePerimeter());
        System.out.println("Rectangle Area: "+r.calculateArea());
        System.out.println("Rectangle Perimeter: "+r.calculatePerimeter());

    }
    static void sayHello(){
        System.out.println("Hello method");
    }

    static int addNumbers(){
        int x = 10;
        int y = 20;
        return x + y;
    }

    static int addNumbers2(int x, int y ){
        return x + y;
    }

    static double addNumbers2(double z, double w) {
        return z + w;
    }
}

