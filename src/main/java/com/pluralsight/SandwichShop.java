package com.pluralsight;
import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double sandwichPrice = 0.00;
        System.out.print("What sandwich size do you want? (1 or 2)\n" +
                "1: Regular: base price $5.45\n" +
                "2: Large: base price $8.95\n");
        int sandwichSize = scanner.nextInt();

        if (sandwichSize == 1) {
            sandwichPrice = 5.45;
        }
        else if (sandwichSize == 2) {
            sandwichPrice = 8.95;
        }
        else {
            System.out.println("Invalid size");
        }


        System.out.println("How old are you?");
        int age = scanner.nextInt();

        if (age <= 17) {
            System.out.println("Your sandwich will be: $" + String.format("%.2f", sandwichPrice * 0.90));
        }
        else if (age >= 65) {
            System.out.println("Your sandwich will be: $" + String.format("%.2f", sandwichPrice * 0.80));
        }
        else {
            System.out.println("Your sandwich will be: $" + String.format("%.2f", sandwichPrice));
        }


    }
}
