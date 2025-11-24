package com.tnsif.assignment4;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice = sc.nextInt();
        int hours = sc.nextInt();
        double cost = sc.nextDouble();

        AirFare obj = null;

        if (choice == 1) {
            obj = new AirIndia(hours, cost);
        } 
        else if (choice == 2) {
            obj = new KingFisher(hours, cost);
        } 
        else if (choice == 3) {
            obj = new Indigo(hours, cost);
        }

        if (obj != null) {
            obj.display();
        }
    }
}