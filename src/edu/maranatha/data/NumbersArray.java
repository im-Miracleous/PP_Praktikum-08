package edu.maranatha.data;

/*
 * PRAKTIKUM 08 "IN234 Paradigma Pemrograman"
 * Nama Program : NumbersArray
 * Deskripsi    : Class yang menampung method-method operasi yang dapat dilakukan untuk array 'numbers'.
 * Penulis      : Miracle Steven Gerrald
 * NRP          : 2472019
 */

import edu.maranatha.exception.ArrayException;
import java.util.Arrays;

public class NumbersArray {
    private Integer[] numbers;

    public NumbersArray() {
        this.numbers = new Integer[0];
    }

    public void increaseArray() {
        numbers = Arrays.copyOf(numbers, numbers.length + 1);
    }

    public void addNumber(int number) throws ArrayException {
        if (number <= 0) {
            throw new ArrayException("Negative number is not allowed.");
        }

        numbers[numbers.length - 1] = number;
    }

    public void deleteLast() throws ArrayException {
        if (numbers.length == 0) {
            throw new ArrayException("Array is empty.");
        }

        numbers = Arrays.copyOf(numbers, numbers.length - 1);
    }

    public void showArray() {
        for (Integer number : numbers) {
            if (number != null) {
                System.out.print(number + " ");
            }
        }
        if (numbers.length != 0) {
            System.out.println();
        }
    }
}
