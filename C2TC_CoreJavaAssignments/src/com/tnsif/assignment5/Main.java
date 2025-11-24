package com.tnsif.assignment5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read CSV input
        String input = sc.nextLine();
        String[] token = input.split(",");

        String stageEvent = token[0];
        String customer = token[1];
        Integer noOfSeats = Integer.parseInt(token[2]);

        TicketBooking tb = new TicketBooking(stageEvent, customer, noOfSeats);

        // Read choice
        int choice = Integer.parseInt(sc.nextLine());

        // Print common details
        System.out.println("Stage event:" + tb.getStageEvent());
        System.out.println("Customer:" + tb.getCustomer());
        System.out.println("Number of seats:" + tb.getNoOfSeats());

        switch (choice) {
            case 1: // CASH
                Double amount1 = Double.parseDouble(sc.nextLine());
                tb.makePayment(amount1);
                break;

            case 2: // WALLET
                Double amount2 = Double.parseDouble(sc.nextLine());
                String wallet = sc.nextLine();
                tb.makePayment(wallet, amount2);
                break;

            case 3: // CREDIT CARD
                String name = sc.nextLine();
                Double amount3 = Double.parseDouble(sc.nextLine());
                String card = sc.nextLine();
                String ccv = sc.nextLine();
                tb.makePayment(card, ccv, name, amount3);
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}