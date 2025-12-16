package edu.maranatha.main;

/*
 * PRAKTIKUM 08 "IN234 Paradigma Pemrograman"
 * Nama Program : NumbersArrayDemo
 * Deskripsi    : Class yang menjalankan/mengeksekusi fungsi Main (Program Utama).
 * Penulis      : Miracle Steven Gerrald
 * NRP          : 2472019
 */

import edu.maranatha.data.NumbersArray;
import edu.maranatha.exception.ArrayException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class NumbersArrayDemo {
    public static void main(String[] args) {
        NumbersArray numArray = new NumbersArray();
        Scanner sc = new Scanner(System.in);

        int choice = 0;
        do {
            System.out.println("========================================");
            System.out.println("1. Add number to array");
            System.out.println("2. Print array");
            System.out.println("3. Delete last entry");
            System.out.println("4. Exit program");

            try {
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        try {
                            System.out.print("Enter number to add: ");
                            int number = sc.nextInt();
                            sc.nextLine();
                            numArray.increaseArray();
                            numArray.addNumber(number);
                        } catch (ArrayException e) {
                            System.out.println(e.getMessage());
                            try {
                                numArray.deleteLast();
                            } catch (ArrayException _) {}
                        } catch (InputMismatchException e) {
                            System.out.println("Please enter a valid input number.");
                            sc.nextLine();
                        }
                        break;
                    case 2:
                        numArray.showArray();
                        break;
                    case 3:
                        try {
                            numArray.deleteLast();
                        } catch (ArrayException e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 4:
                        System.out.println("Exiting program...");
                        break;
                    default:
                        throw new IllegalStateException("Unexpected value: " + choice);
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid choice.");
                sc.nextLine();
            } catch (IllegalStateException e) {
                System.out.println("Please enter a valid number (1-5).");
            }
        } while (choice != 4);

        sc.close();
    }
}
