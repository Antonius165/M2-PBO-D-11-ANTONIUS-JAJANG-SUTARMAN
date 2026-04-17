/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import object.Hello;
 
public class HelloMain {
    //membuat mai agar program bisa dijalankan dari file ini
   public static void main(String[] args) {
        //membuatnama object dari class Hello yang
        //berasal dari package object
        Hello mahasiswa = new Hello();
        //memanggil method Tampil Hello melalui object yang bernama mahasiswa
        mahasiswa.TampilHello();
    }
}
