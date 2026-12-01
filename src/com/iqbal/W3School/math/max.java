package com.iqbal.W3School.math;

public class max {
    public static void main(String[] args) {

        // Mencari nilai terbesar
        System.out.println(Math.max(40, 50));

        // Mencari nilai terkecil
        System.out.println(Math.min(-20, -100));

        // Menghitung hasil pangkat
        System.out.println(Math.sqrt(81));

        // Math abis ini bisa digunakan untuk menghitung selisih pada sebuah angka dan mengembalikan nilai yang awalnya negatif menjadi positif, jika bilangannya positif maka akan tetap positif
        System.out.println("Selilish " + Math.abs(100-200));
        System.out.println(Math.abs(-7.8));

        // Ini mempangkatkan bilangan x dengan y Math.poe(x,y);
        System.out.println(Math.pow(2, 3));
    }
}
