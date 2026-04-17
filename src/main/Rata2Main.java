/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import object.Rata2;

/**
 *
 * @author LENOVO
 */
public class Rata2Main {
public static void main(String[] args) {

        // Membuat object
        Rata2 data = new Rata2();

        // Mengisi nilai menggunakan setter
        data.setBil1(70);
        data.setBil2(85);
        data.setBil3(90);

        // Menampilkan nilai menggunakan getter
        System.out.println("Bilangan 1 : " + data.getBil1());
        System.out.println("Bilangan 2 : " + data.getBil2());
        System.out.println("Bilangan 3 : " + data.getBil3());

        // Memanggil method hitung rata-rata
        System.out.println("Nilai Rata-rata : " + data.hitungRata2());
    }    
}
