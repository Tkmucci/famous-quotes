package com.pluralsight;

import java.util.Scanner;

public class FamousQuotes {

    //Declaring all my reusable variables here
    static Scanner userInput = new Scanner(System.in);
    static int quoteChoiceNumber = 1;

    public static void main(String[] args) {
        //creating an array of strings to store 10 quotes,
        //add 10 of your favorite quotes to the array
        String[] quotes = new String[10];

        quotes[0] = "The only way to do great work is to love what you do. - Steve Jobs";
        quotes[1] = "In three words I can sum up everything I've learned about life: it goes on. - Robert Frost";
        quotes[2] = "The best way to predict the future is to invent it. - Alan Kay";
        quotes[3] = "The only limit to our realization of tomorrow will be our doubts of today. - Franklin D. Roosevelt";
        quotes[4] = "The only thing we have to fear is fear itself. - Franklin D. Roosevelt";
        quotes[5] = "The future belongs to those who believe in the beauty of their dreams. - Eleanor Roosevelt";
        quotes[6] = "Remember to work hard, and be kind to others. - Steve Jobs";
        quotes[7] = "Success is not final, failure is not fatal: It is the courage to continue that counts. - Winston Churchill";
        quotes[8] = "It's always light at the end of the tunnel. - Albert Einstein";
        quotes[9] = "Believe you can and you're halfway there. - Theodore Roosevelt";

//        int quoteNumber = 1;
//        for (int i = 0; i < quotes.length; i++) {
//            System.out.println(quoteNumber ++ + ".) " + quotes[i] + "\n");
//        }

        //Looping through the array of quotes and printing them out to the user, one at a time, based on the number they choose
        while (quoteChoiceNumber != 0) {

            //Getting a random quote
            quoteChoiceNumber = (int)(Math.random() * 10) + 1;
            System.out.println(quotes[quoteChoiceNumber - 1]);



//            try {
//                System.out.print("Pick a number between 1 and 10 for a quote: ");
//                quoteChoiceNumber = userInput.nextInt();
//                System.out.println(quotes[quoteChoiceNumber - 1]);
//
//            } catch (Exception e) {
//
//                System.out.println("Invalid input. Please enter a number between 1 and 10.");
//
//            }
//            userInput.nextLine();


            System.out.println("Enter 0 to exit.");

            //Asking the user if they want to try again
            System.out.print("\nWant to try again? (1): ");
            quoteChoiceNumber = userInput.nextInt();
            System.out.println("\n");




        }


    }
}
