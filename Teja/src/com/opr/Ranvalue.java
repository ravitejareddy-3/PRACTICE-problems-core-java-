package com.opr;


import java.util.Random;
import java.util.Scanner;

public class Ranvalue {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int ran = 1 + random.nextInt(9); 
        System.out.println("Random number generated (for testing): " + ran);

        int attempts = 0;
        boolean repeat = true;

        while (attempts < 3 && repeat) {
            System.out.print("Enter a value: ");
            int num = scanner.nextInt();

            if (num == ran) {
                System.out.println(" Correct! Both are equal: " + num);
            } else if (num < ran) {
                System.out.println(" Too small!");
            } else {
                System.out.println(" Too big!");
            }

            attempts++;

            if (attempts < 3) {
                System.out.print("Do you want to try again? (yes/no): ");
                String response = scanner.next();
                repeat = isEqualIgnoreCase(response, "yes");
            } else {
                System.out.println(" Maximum attempts reached.");
            }
        }

        System.out.println("Thanks you");
        scanner.close();
    }

    private static boolean isEqualIgnoreCase(String input, String target) {
        return input != null && input.equalsIgnoreCase(target);
    }
}
