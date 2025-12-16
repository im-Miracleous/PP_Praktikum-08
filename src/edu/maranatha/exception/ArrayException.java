package edu.maranatha.exception;

/*
 * PRAKTIKUM 08 "IN234 Paradigma Pemrograman"
 * Nama Program : ArrayException
 * Deskripsi    : Class khusus yang mendeklarasikan sebuah pengecualian (User-Defined Exception) untuk array 'numbers'.
 * Penulis      : Miracle Steven Gerrald
 * NRP          : 2472019
 */

public class ArrayException extends Exception {
    public ArrayException(String message) {
        super(message);
    }
}
