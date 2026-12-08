package com.joysistvi.s11.activity;

public class MathMethods_Activity {

    public static void main(String[] args) {

        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
        System.out.println("   JAVA MATH METHODS ACTIVITY");
        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");


        // 1. Math.abs() - Temperature Difference
        double morningTemp = 27.5;
        double afternoonTemp = 35.0;

        System.out.println("\n1. TEMPERATURE");
        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
        double difference = Math.abs(morningTemp - afternoonTemp);

        System.out.println("Temperature Difference: " + difference + "°C");

        // 2. Math.max() - Highest Exam Score
        // Gets the higher score between two students.
        int student1 = 85;
        int student2 = 95;
        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

        System.out.println("\n2. HIGHEST EXAM SCORE");
        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
        System.out.println("Student 1: " + student1);
        System.out.println("Student 2: " + student2);
        System.out.println("Highest Score: " + Math.max(student1, student2));

        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");


        // 3. Math.ceil() - Required Vehicle Trips
        // Rounds up because all passengers must be transported.
        double passengers = 10;
        double capacity = 2;
        double trips = Math.ceil(passengers / capacity);


        System.out.println("\n3. REQUIRED VEHICLE TRIPS");
        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
        System.out.println("Total Passengers: " + (int) passengers);
        System.out.println("Vehicle Capacity: " + (int) capacity);
        System.out.println("Required Trips: " + (int) trips);

        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

        // 4. Math.random() - Raffle Number Generator
        // Generates a random whole number from 1 to 10.
        int raffleNumber = (int) (Math.random() * 25) + 1;

        System.out.println("\n4. DICE ");
        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
        System.out.println("Your Dice Number: " + raffleNumber);
        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

    }
}