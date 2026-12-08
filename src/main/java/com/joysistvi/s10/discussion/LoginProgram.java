package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String registeredEmail = "siel@gmail.com";
        String registeredPassword = "sielganda_11";

        System.out.println("♡♡♡ LOGIN ♡♡♡");

        for (int attempt = 1; attempt <= 3; attempt++) {

            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                System.out.println("♡♡♡♡♡♡♡-----------------------♡♡♡♡♡♡♡");
                System.out.println("Login Successful, Welcome to Codego!");
                System.out.println("♡♡♡♡♡♡♡-----------------------♡♡♡♡♡♡♡");
                break;

            } else if (attempt == 1 || attempt == 2) {
                System.out.println("♡♡♡♡♡♡♡-----------------------♡♡♡♡♡♡♡");
                System.out.println("Invalid email or password. Try again.");
                System.out.println("♡♡♡♡♡♡♡--------------------- -♡♡♡♡♡♡♡");

            } else {
                System.out.println("♡♡♡♡♡♡♡------------------------------♡♡♡♡♡♡♡");
                System.out.println("Maximum attempts reached. Program terminated.");
                break;

            }
        }

        scanner.close();
    }
}