
package com.joysistvi.s06.activity.LoadRegistrationSimulator;

import java.util.Scanner;

public class LoadRegistrationSimulator_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
        System.out.println("    SMART LOAD REGISTRATION");
        System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

        System.out.println("\nDial *123# to access Smart Services");
        System.out.print("Enter USSD Code: ");
        String code = scanner.nextLine();

        if (code.equals("*123#")) {

            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
            System.out.println("        LOAD REGISTRATION");
            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

            System.out.println("(1) POWER ALL");
            System.out.println("(2) UNLI 5G");
            System.out.println("(3) DAILY DATA");
            System.out.println("(4) MAGIC DATA");
            System.out.println("(5) ALL DATA");
            System.out.println("(6) ALL-IN");
            System.out.print("Enter a choice: ");

            int choice = scanner.nextInt();

            String promoName = "";
            String promoDetails = "";

            switch (choice) {

                case 1:
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
                    System.out.println("       POWER ALL PROMOS");
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

                    System.out.println("(1) POWER ALL 59");
                    System.out.println("(2) POWER ALL 99");
                    System.out.println("(3) POWER ALL 109");
                    System.out.print("Enter a choice: ");

                    int power = scanner.nextInt();

                    switch (power) {
                        case 1:
                            promoName = "POWER ALL 59";
                            promoDetails = "5 GB + 3 GB 5G + Unli Calls and Texts";
                            break;
                        case 2:
                            promoName = "POWER ALL 99";
                            promoDetails = "7 GB App Bundle + 10 GB + 4 GB 5G + Unli Calls and Texts";
                            break;
                        case 3:
                            promoName = "POWER ALL FB 109";
                            promoDetails = "Unli Facebook + App Bundle + 10 GB + 4 GB 5G";
                            break;
                        default:
                            System.out.println("Invalid promo choice!");
                    }
                    break;

                case 2:
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
                    System.out.println("         UNLI 5G PROMOS");
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

                    System.out.println("(1) UNLI 5G 30");
                    System.out.println("(2) UNLI 5G 90");
                    System.out.println("(3) UNLI 5G 195");
                    System.out.print("Enter a choice: ");

                    int unli = scanner.nextInt();

                    switch (unli) {
                        case 1:
                            promoName = "UNLI 5G 30";
                            promoDetails = "Unlimited 5G with non-stop data for 1 day";
                            break;
                        case 2:
                            promoName = "UNLI 5G 90";
                            promoDetails = "Unlimited 5G with non-stop data for 3 days";
                            break;
                        case 3:
                            promoName = "UNLI 5G 195";
                            promoDetails = "Unlimited 5G with non-stop data for 7 days";
                            break;
                        default:
                            System.out.println("Invalid promo choice!");
                    }
                    break;

                case 3:
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
                    System.out.println("       DAILY DATA PROMOS");
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

                    System.out.println("(1) DAILY DATA 50");
                    System.out.println("(2) DAILY DATA 105");
                    System.out.println("(3) DAILY DATA 200");
                    System.out.print("Enter a choice: ");

                    int daily = scanner.nextInt();

                    switch (daily) {
                        case 1:
                            promoName = "DAILY DATA 50";
                            promoDetails = "1 GB per day for 3 days";
                            break;
                        case 2:
                            promoName = "DAILY DATA 105";
                            promoDetails = "1 GB per day for 7 days";
                            break;
                        case 3:
                            promoName = "DAILY DATA 200";
                            promoDetails = "1 GB per day for 15 days";
                            break;
                        default:
                            System.out.println("Invalid promo choice!");
                    }
                    break;

                case 4:
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
                    System.out.println("        MAGIC DATA PROMOS");
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

                    System.out.println("[1] MAGIC DATA+ 199");
                    System.out.println("[2] MAGIC DATA+ 299");
                    System.out.println("[3] MAGIC DATA+ 399");
                    System.out.print("Enter a choice: ");

                    int magic = scanner.nextInt();

                    switch (magic) {
                        case 1:
                            promoName = "MAGIC DATA+ 199";
                            promoDetails = "Non-expiring data offer";
                            break;
                        case 2:
                            promoName = "MAGIC DATA+ 299";
                            promoDetails = "Non-expiring data offer";
                            break;
                        case 3:
                            promoName = "MAGIC DATA+ 399";
                            promoDetails = "Non-expiring data offer";
                            break;
                        default:
                            System.out.println("Invalid promo choice!");
                    }
                    break;

                case 5:
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
                    System.out.println("       ALL DATA PROMOS");
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

                    System.out.println("(1) ALL DATA 50");
                    System.out.println("(2) ALL DATA 99");
                    System.out.println("(3) ALL DATA 299");
                    System.out.print("Enter a choice: ");

                    int data = scanner.nextInt();

                    switch (data) {
                        case 1:
                            promoName = "ALL DATA 50";
                            promoDetails = "All-access mobile data";
                            break;
                        case 2:
                            promoName = "ALL DATA 99";
                            promoDetails = "All-access data with 5G data";
                            break;
                        case 3:
                            promoName = "ALL DATA 299";
                            promoDetails = "All-access mobile data";
                            break;
                        default:
                            System.out.println("Invalid promo choice!");
                    }
                    break;

                case 6:
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
                    System.out.println("         ALL-IN PROMOS");
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

                    System.out.println("(1) UNLI 5G+ 55");
                    System.out.println("(2) UNLI 5G+ 115");
                    System.out.println("(3) UNLI 5G+ 225");
                    System.out.print("Enter a choice: ");

                    int allin = scanner.nextInt();

                    switch (allin) {
                        case 1:
                            promoName = "UNLI 5G+ 55";
                            promoDetails = "Unlimited 5G, non-stop data, calls and texts for 1 day";
                            break;
                        case 2:
                            promoName = "UNLI 5G+ 115";
                            promoDetails = "Unlimited 5G, non-stop data, calls and texts for 3 days";
                            break;
                        case 3:
                            promoName = "UNLI 5G+ 225";
                            promoDetails = "Unlimited 5G, non-stop data, calls and texts for 7 days";
                            break;
                        default:
                            System.out.println("Invalid promo choice!");
                    }
                    break;

                default:
                    System.out.println("Invalid main menu choice!");
            }

            if (!promoName.equals("")) {

                System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
                System.out.println("         PROMO DETAILS");
                System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

                System.out.println("\n*** " + promoName + " Promo ***");
                System.out.println("-> " + promoDetails);

                System.out.println("(1) Subscribe");
                System.out.println("(2) Exit");
                System.out.print("Enter a choice: ");

                int action = scanner.nextInt();

                if (action == 1) {
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
                    System.out.println("    SUBSCRIPTION SUCCESSFUL!");
                    System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

                    System.out.println("\nYou are now subscribed to " + promoName);
                }
                else if (action == 2) {
                    System.out.println("\nThank you for using Smart Services!");
                }
                else {
                    System.out.println("Invalid choice!");
                }
            }

        }
        else {
            System.out.println("\n♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");
            System.out.println("       INVALID USSD CODE");
            System.out.println("♡♡♡♡♡♡♡-----------------♡♡♡♡♡♡♡");

            System.out.println("Please dial *123#.");
        }

        scanner.close();
    }
}
