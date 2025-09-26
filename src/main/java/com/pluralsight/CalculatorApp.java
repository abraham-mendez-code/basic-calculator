package com.pluralsight;

import java.util.Scanner;

public class CalculatorApp {

    public static void main(String[] args) {

        // Create a scanner object to read input
        Scanner userInput = new Scanner(System.in);

        // Print message requesting the first number
        System.out.print("Enter the first number: ");

        // Read the next integer value input and store it in firstNum
        int firstNum = userInput.nextInt();

        // Print message requesting the second number
        System.out.print("Enter the second number: ");

        // Read the next integer value input and store it in secondNum
        int secondNum = userInput.nextInt();

        // Clear the buffer
        userInput.nextLine();

        // Display possible calculations and request a selection
        System.out.println("Possible calculations: "
                + "\n\t(A)dd\n\t(S)ubtract\n\t(M)ultiply\n\t(D)ivide\nPlease select an option: " );

        // Read the next line and store it in selection, setting it to lowerCase
        String selection = userInput.nextLine().toLowerCase();

        // Decision tree determining which operation was selected and printing out the calculation and result
        if (selection.startsWith("a")) {
            int result = firstNum + secondNum;
            System.out.println(firstNum + " + " + secondNum + " = " + result);
        } else if (selection.startsWith("s")) {
            int result = firstNum - secondNum;
            System.out.println(firstNum + " - " + secondNum + " = " + result);
        } else if (selection.startsWith("m")) {
            int result = firstNum * secondNum;
            System.out.println(firstNum + " * " + secondNum + " = " + result);
        } else if (selection.startsWith("d")) {
            int result = firstNum / secondNum;
            System.out.println(firstNum + " / " + secondNum + " = " + result);
        } else {
            System.out.println(selection.charAt(0) + " is an invalid input please try again and select from A, S, M, or D");
        }

    }

}
