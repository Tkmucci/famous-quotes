package com.pluralsight;

import java.util.Scanner;

public class FamousQuotes {

    static Scanner userInput = new Scanner(System.in);
    static int quoteChoiceNumber;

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
        quotes[6] = "The only way to do great work is to love what you do. - Steve Jobs";
        quotes[7] = "The only way to do great work is to love what you do. - Steve Jobs";
        quotes[8] = "The only way to do great work is to love what you do. - Steve Jobs";
        quotes[9] = "The only way to do great work is to love what you do. - Steve Jobs";

//        int quoteNumber = 1;
//        for (int i = 0; i < quotes.length; i++) {
//            System.out.println(quoteNumber ++ + ".) " + quotes[i] + "\n");
//        }

        System.out.print("Pick a number between 1 and 10 for a quote: ");
        quoteChoiceNumber = userInput.nextInt();
        System.out.println(quotes[quoteChoiceNumber - 1]);


    }
}
