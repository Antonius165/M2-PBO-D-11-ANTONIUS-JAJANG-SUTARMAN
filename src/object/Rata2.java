/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package object;

/**
 *
 * @author LENOVO
 */
public class Rata2 {
     // Atribut / Variabel
    private double bil1;
    private double bil2;
    private double bil3;

    // Method Setter
    public void setBil1(double bil1){
        this.bil1 = bil1;
    }

    public void setBil2(double bil2){
        this.bil2 = bil2;
    }

    public void setBil3(double bil3){
        this.bil3 = bil3;
    }

    // Method Getter
    public double getBil1(){
        return bil1;
    }

    public double getBil2(){
        return bil2;
    }

    public double getBil3(){
        return bil3;
    }

    // Method tambahan untuk menghitung rata-rata
    public double hitungRata2(){
        return (bil1 + bil2 + bil3) / 3;
    }
}
