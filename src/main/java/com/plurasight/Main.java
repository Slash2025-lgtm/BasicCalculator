package com.plurasight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner Keyboard = new Scanner(System.in);

        System.out.println("Value of First Number: ");
        double FirstNumber = Keyboard.nextDouble();

        System.out.println("Value of Second Number: ");
        double SecondNumber = Keyboard.nextDouble();
        Keyboard.nextLine();

        System.out.println("Add: + \n Subtract: - \n Multiply: * \n Divide: / \n Please Type the sign of the operation: ");
        String Operation = Keyboard.nextLine();

        if (Operation.equals("+")) {
            System.out.println(FirstNumber + " * " + SecondNumber + " = " + (FirstNumber + SecondNumber));
        } else if (Operation.equals("-")) {
            System.out.println(FirstNumber + " * " + SecondNumber + " = " + (FirstNumber - SecondNumber));
        } else if (Operation.equals("*")) {
            System.out.println(FirstNumber + " * " + SecondNumber + " = " + (FirstNumber * SecondNumber));
        } else if (Operation.equals("/")) {
            System.out.println(FirstNumber + " * " + SecondNumber + " = " + (FirstNumber / SecondNumber));
        }
    }
}
