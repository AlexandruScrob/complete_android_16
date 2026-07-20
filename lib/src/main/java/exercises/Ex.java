package exercises;

import java.util.Arrays;
import java.util.Scanner;

public class Ex {
    // 1.
    public static void divisionAndRemainder(){

        System.out.println("Enter number 1 and number 2: ");
        Scanner s1 = new Scanner(System.in);
        int num1 = s1.nextInt();
        int num2 = s1.nextInt();

        System.out.println("Division: " + (float) num1/num2);
        System.out.println("Remainder: " + (float) num1%num2);
    }

    //2.
    public static void areaAndPerimeterCircle(){
        System.out.println("Enter Circle Radius: ");
        Scanner s1 = new Scanner(System.in);
        float radius = s1.nextFloat();

        System.out.println("Area: " + (float) Math.PI * radius * radius);
        System.out.println("Perimeter: " + (float) 2 * 3.14 * radius);
    }

    //3.
    public static void decimalToBinary(){
        System.out.println("Enter Decimal: ");
        Scanner s1 = new Scanner(System.in);
        int decimal = s1.nextInt();

        // array to store binary number
        int[] binaryNum = new int[1000];

        int i = 0;
        while (decimal != 0) {
            binaryNum[i++] = decimal % 2;
            decimal = decimal / 2;
        }

        for (int j = i - 1; j >= 0; j--)
            System.out.print(binaryNum[j]);
    }

    //4.
    public static void countChar() {
        System.out.println("Enter String: ");
        Scanner s1 = new Scanner(System.in);
        String stringVal = s1.next();

        char[] ch = stringVal.toCharArray();

        int letter = 0;
        int space = 0;
        int num = 0;
        int other = 0;

        for (int i =0; i<stringVal.length(); i++){
            if (Character.isLetter(ch[i])) {
                letter++;
            } else if (Character.isDigit(ch[i])) {
                num++;
            } else if (Character.isSpaceChar(ch[i])) {
                space++;
            } else {
                other++;
            }
        }

        System.out.println("letter: " + letter);
        System.out.println("space: " + space);
        System.out.println("number: " + num);
        System.out.println("other: " + other);
    }

    //5.
    public static void reverseString(){
        System.out.println("Enter String: ");
        Scanner s1 = new Scanner(System.in);
        char[] arrayVal = s1.next().toCharArray();
        char[] reversedVal = new char[arrayVal.length];

        for (int i = arrayVal.length; i>0; i--)
        {
            reversedVal[arrayVal.length-i] = arrayVal[i-1];
        }
        System.out.println("Reversed String: " + new String(reversedVal));
    }

    //6.
    public static void multiplyElements() {
        System.out.println("Enter First array: ");
        Scanner s1 = new Scanner(System.in);
        int[] firstArray = convertStringToArray(s1.nextLine().split(","));

        Scanner s2 = new Scanner(System.in);
        int[] secondArray = convertStringToArray(s2.nextLine().split(","));

        if (firstArray.length != secondArray.length) {
            System.out.println("Different arrays length");
            return;
        }

        int[] multiply = new int[firstArray.length];

        for (int i=0; i<firstArray.length; i++){
            multiply[i] = firstArray[i] * secondArray[i];
        }

        System.out.println("Multiply Array: " + Arrays.toString(multiply));
    }

    //_6.
    public static int[] convertStringToArray(String[] arrayStr){
        int[] intArray = new int[arrayStr.length];

        for (int i = 0; i < arrayStr.length; i++) {
            try {
                intArray[i] = Integer.parseInt(arrayStr[i]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: " + arrayStr[i]);
            }

        }
        return intArray;
    }

    //7.
    public static void countEvenUneven(){
        System.out.println("Enter Numbers array: ");
        Scanner s1 = new Scanner(System.in);
        int[] numbersArray = convertStringToArray(s1.nextLine().split(","));
        int even =0;
        int uneven = 0;

        for (int value : numbersArray){
            if (value % 2 == 0) {
                even++;
            } else {
                uneven++;
            }
        }
        System.out.println("Even: " + even + "\n" + "Uneven: " + uneven);
    }

    //8.
    public static void pyramidRows(){
        System.out.println("Number of rows: ");
        Scanner s1 = new Scanner(System.in);
        int rows = s1.nextInt();

        for (int i =1; i<=rows; i++){
            String pattern = " ".repeat(rows-i + 1) + (i + " ").repeat(i) + " ".repeat(rows-i);
            System.out.println(pattern);
        }
    }

    //9.
    public static void addMatrixElements() {
        System.out.println("Enter Numbers Matrix 1: ");
        Scanner s1 = new Scanner(System.in);
        int[][] firstMatrix = convertStringToMatrix(s1.nextLine(), " ",",");
        System.out.println("Enter Numbers Matrix 2: ");
        Scanner s2 = new Scanner(System.in);
        int[][] secondMatrix = convertStringToMatrix(s2.nextLine(), " ",",");

        int numRows = firstMatrix.length;
        int numCols = firstMatrix[0].length;

        int[][] addMatrix = new int[numRows][numCols];
        for (int i = 0; i < firstMatrix.length; i++) {
            for (int j = 0; j < firstMatrix[i].length; j++) {
                addMatrix[i][j] = firstMatrix[i][j] + secondMatrix[i][j];
            }
        }

        System.out.println("Add Matrix: " + Arrays.deepToString(addMatrix));
    }


    //_9.
    public static int[][] convertStringToMatrix(String input, String rowDelimiter, String elementDelimiter){
        String[] rows = input.split(rowDelimiter);
        int numRows = rows.length;
        int numCols = rows[0].split(elementDelimiter).length;
        int[][] matrix = new int[numRows][numCols];

        for (int i = 0; i < numRows; i++) {
            String[] elements = rows[i].split(elementDelimiter);
            for (int j = 0; j < numCols; j++) {
                matrix[i][j] = Integer.parseInt(elements[j]);
            }
        }
        return matrix;
    }

    //10.
    public static void averageArray() {
        System.out.println("Enter array: ");
        Scanner s1 = new Scanner(System.in);
        int[] numArray = convertStringToArray(s1.nextLine().split(","));

        int sum = 0;
        for (int num : numArray) {sum +=num;}

        System.out.println("Average value: " + sum/numArray.length);

    }
}




