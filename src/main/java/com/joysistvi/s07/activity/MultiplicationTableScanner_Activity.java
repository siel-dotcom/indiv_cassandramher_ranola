package com.joysistvi.s07.activity;

import java.util.Scanner;

public class MultiplicationTableScanner_Activity {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a multiplication table:");
        System.out.println("♡♡♡♡♡------------------♡♡♡♡♡");
        int table = input.nextInt();

        System.out.println("Multiplication Table of " + table);

        for (int x = 1; x <= 10; x++) {
            System.out.println( table + " x " + x + " = " + (table * x));
        }
        System.out.println("♡♡♡♡♡♡♡♡*************************♡♡♡♡♡♡♡");
        input.close();
    }
}
