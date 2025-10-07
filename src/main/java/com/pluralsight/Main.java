package com.pluralsight;

import java.util.Scanner;



public class Main {

    private static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {

        do{
            try{
                promptUserForQuoteToDisplay();
            }
            catch (Exception e){
                System.out.println("Invalid selection!");
            }
            System.out.println("Would you like to see another? (Y/N)");
        }   while (scanner.nextLine().equalsIgnoreCase("Y"));


    }

    private static void promptUserForQuoteToDisplay(){
        String[] quotes = new String[10];

        // Fill the array using indexes
        quotes[0] = "The only way to do great work is to love what you do. – Steve Jobs";
        quotes[1] = "In the middle of every difficulty lies opportunity. – Albert Einstein";
        quotes[2] = "Success is not final, failure is not fatal: It is the courage to continue that counts. – Winston Churchill";
        quotes[3] = "Don’t watch the clock; do what it does. Keep going. – Sam Levenson";
        quotes[4] = "The best way to predict the future is to invent it. – Alan Kay";
        quotes[5] = "Believe you can and you're halfway there. – Theodore Roosevelt";
        quotes[6] = "The harder you work for something, the greater you’ll feel when you achieve it.";
        quotes[7] = "Dream big and dare to fail. – Norman Vaughan";
        quotes[8] = "What we think, we become. – Buddha";
        quotes[9] = "Do something today that your future self will thank you for.";

        System.out.println("Please enter a quote to display, 1-10:");


        int number = Integer.parseInt(scanner.nextLine());


        System.out.println(quotes[number - 1]);
    }
}