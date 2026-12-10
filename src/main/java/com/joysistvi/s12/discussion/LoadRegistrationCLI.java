
package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class LoadRegistrationCLI {

    static Scanner scanner = new Scanner(System.in);
    static boolean running = true;

    public static void main(String[] args) {
        dialUssdCode();
    }

    // USSD CODE
    public static void dialUssdCode() {

        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
        System.out.println("    SMART LOAD REGISTRATION");
        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

        System.out.println("\nDial *123# to access Smart Services");
        System.out.print("Enter USSD Code: ");

        String code = scanner.nextLine();

        if (code.equals("*123#")) {
            promptMainMenu();
        } else {
            System.out.println("\n♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
            System.out.println("       INVALID USSD CODE");
            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
            System.out.println("Please dial *123#.");
        }
    }

    // MAIN MENU
    public static void promptMainMenu() {

        while (running) {

            clearScreen();

            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
            System.out.println("       LOAD REGISTRATION");
            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

            System.out.println("(1) POWER ALL");
            System.out.println("(2) UNLI 5G");
            System.out.println("(3) DAILY DATA");
            System.out.println("(4) MAGIC DATA");
            System.out.println("(5) ALL DATA");
            System.out.println("(6) ALL-IN");
            System.out.println("(0) Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    powerAllPromo();
                    break;

                case 2:
                    unli5GPromo();
                    break;

                case 3:
                    dailyDataPromo();
                    break;

                case 4:
                    magicDataPromo();
                    break;

                case 5:
                    allDataPromo();
                    break;

                case 6:
                    allInPromo();
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid main menu choice!");
                    break;
            }
        }

        System.out.println("\nThank you for using Smart Services!");
    }

    // POWER ALL PROMOS
    public static void powerAllPromo() {

        while (running) {

            clearScreen();

            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
            System.out.println("       POWER ALL PROMOS");
            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

            System.out.println("(1) POWER ALL 59");
            System.out.println("(2) POWER ALL 99");
            System.out.println("(3) POWER ALL 109");
            System.out.println("(4) Back");
            System.out.println("(0) Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("POWER ALL 59",
                            "5 GB + 3 GB 5G + Unli Calls and Texts");
                    return;

                case 2:
                    promoDetailsMenu("POWER ALL 99",
                            "7 GB App Bundle + 10 GB + 4 GB 5G + Unli Calls and Texts");
                    return;

                case 3:
                    promoDetailsMenu("POWER ALL FB 109",
                            "Unli Facebook + App Bundle + 10 GB + 4 GB 5G");
                    return;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid promo choice!");
                    break;
            }
        }
    }

    // UNLI 5G PROMOS
    public static void unli5GPromo() {

        while (running) {

            clearScreen();

            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
            System.out.println("         UNLI 5G PROMOS");
            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

            System.out.println("(1) UNLI 5G 30");
            System.out.println("(2) UNLI 5G 90");
            System.out.println("(3) UNLI 5G 195");
            System.out.println("(4) Back");
            System.out.println("(0) Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("UNLI 5G 30",
                            "Unlimited 5G with non-stop data for 1 day");
                    return;

                case 2:
                    promoDetailsMenu("UNLI 5G 90",
                            "Unlimited 5G with non-stop data for 3 days");
                    return;

                case 3:
                    promoDetailsMenu("UNLI 5G 195",
                            "Unlimited 5G with non-stop data for 7 days");
                    return;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid promo choice!");
                    break;
            }
        }
    }

    // DAILY DATA PROMOS
    public static void dailyDataPromo() {

        while (running) {

            clearScreen();

            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
            System.out.println("       DAILY DATA PROMOS");
            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

            System.out.println("(1) DAILY DATA 50");
            System.out.println("(2) DAILY DATA 105");
            System.out.println("(3) DAILY DATA 200");
            System.out.println("(4) Back");
            System.out.println("(0) Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("DAILY DATA 50",
                            "1 GB per day for 3 days");
                    return;

                case 2:
                    promoDetailsMenu("DAILY DATA 105",
                            "1 GB per day for 7 days");
                    return;

                case 3:
                    promoDetailsMenu("DAILY DATA 200",
                            "1 GB per day for 15 days");
                    return;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid promo choice!");
                    break;
            }
        }
    }

    // MAGIC DATA PROMOS
    public static void magicDataPromo() {

        while (running) {

            clearScreen();

            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
            System.out.println("        MAGIC DATA PROMOS");
            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

            System.out.println("[1] MAGIC DATA+ 199");
            System.out.println("[2] MAGIC DATA+ 299");
            System.out.println("[3] MAGIC DATA+ 399");
            System.out.println("(4) Back");
            System.out.println("(0) Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("MAGIC DATA+ 199",
                            "Non-expiring data offer");
                    return;

                case 2:
                    promoDetailsMenu("MAGIC DATA+ 299",
                            "Non-expiring data offer");
                    return;

                case 3:
                    promoDetailsMenu("MAGIC DATA+ 399",
                            "Non-expiring data offer");
                    return;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid promo choice!");
                    break;
            }
        }
    }

    // ALL DATA PROMOS
    public static void allDataPromo() {

        while (running) {

            clearScreen();

            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
            System.out.println("       ALL DATA PROMOS");
            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

            System.out.println("(1) ALL DATA 50");
            System.out.println("(2) ALL DATA 99");
            System.out.println("(3) ALL DATA 299");
            System.out.println("(4) Back");
            System.out.println("(0) Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("ALL DATA 50",
                            "All-access mobile data");
                    return;

                case 2:
                    promoDetailsMenu("ALL DATA 99",
                            "All-access data with 5G data");
                    return;

                case 3:
                    promoDetailsMenu("ALL DATA 299",
                            "All-access mobile data");
                    return;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid promo choice!");
                    break;
            }
        }
    }

    // ALL-IN PROMOS
    public static void allInPromo() {

        while (running) {

            clearScreen();

            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
            System.out.println("         ALL-IN PROMOS");
            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

            System.out.println("(1) UNLI 5G+ 55");
            System.out.println("(2) UNLI 5G+ 115");
            System.out.println("(3) UNLI 5G+ 225");
            System.out.println("(4) Back");
            System.out.println("(0) Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1:
                    promoDetailsMenu("UNLI 5G+ 55",
                            "Unlimited 5G, non-stop data, calls and texts for 1 day");
                    return;

                case 2:
                    promoDetailsMenu("UNLI 5G+ 115",
                            "Unlimited 5G, non-stop data, calls and texts for 3 days");
                    return;

                case 3:
                    promoDetailsMenu("UNLI 5G+ 225",
                            "Unlimited 5G, non-stop data, calls and texts for 7 days");
                    return;

                case 4:
                    return;

                case 0:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid promo choice!");
                    break;
            }
        }
    }

    // PROMO DETAILS MENU
    public static void promoDetailsMenu(String promoName,
                                        String promoDetails) {

        while (running) {

            clearScreen();

            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
            System.out.println("         PROMO DETAILS");
            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

            System.out.println("\n*** " + promoName + " Promo ***");
            System.out.println("-> " + promoDetails);

            System.out.println("(1) Subscribe");
            System.out.println("(2) Exit");

            int action = getInput("Enter a choice: ");

            switch (action) {

                case 1:
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
                    System.out.println("    SUBSCRIPTION SUCCESSFUL!");
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

                    System.out.println("\nYou are now subscribed to "
                            + promoName);

                    running = false;
                    return;

                case 2:
                    running = false;
                    return;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }

    // VALID INTEGER INPUT
    public static int getInput(String prompt) {

        while (true) {

            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid input. Please enter a number.");
            }
        }
    }
c
    // CLEAR TERMINAL
    public static void clearScreen() {

        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
