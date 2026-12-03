package com.joysistvi.s04;

public class Operator_Activity {
    public static void main(String[] args) {

        int age = 21;
        boolean hasValidID = true;

        boolean isWeekend = false;
        boolean isHoliday = true;

        int score = 12;

        int num = 5;
        int num2 = 20;

        System.out.println("♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡");
        System.out.println("♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡");
        System.out.println("♡LOGICAL & TERNARY OPERATORS ACTIVITY♡");
        System.out.println("♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡");
        System.out.println("♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡");
        System.out.println("Allowed to enter event :" + ((age >= 21) && hasValidID));
        System.out.println("No classes today       :" + (isWeekend || isHoliday));
        System.out.println("Exam Result            :" + ((score >= 90) ? "Failed" : "Passed"));
        System.out.println("Larger Number          :" + ((num > num2) ? num : num2));
        System.out.println("♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡");
        System.out.println("♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡♡");
    }
}

