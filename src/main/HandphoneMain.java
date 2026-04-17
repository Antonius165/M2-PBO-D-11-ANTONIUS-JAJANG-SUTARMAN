/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author LENOVO
 */
import java.io.*;
import object.Handphone;
public class HandphoneMain 
{
    public static void main (String [] args) throws Exception
    {
        BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
        
        //instance of class
        Handphone hp = new Handphone();
        
        //inpuut
        System.out.print("Masukkan merk handphone : ");
        String merk_hp = br.readLine();
        System.out.print("Masukkan tipe handphone : ");
        String tipe_hp = br.readLine();
        System.out.print("Masukkan warna handphone : ");
        String warna_hp = br.readLine();
        System.out.print("Masukkan harga handphone : ");
        double harga_hp = Double.parseDouble(br.readLine());
        
        hp.setMerk(merk_hp);
        hp.setTipe(tipe_hp);
        hp.setWarna(warna_hp);
        hp.setHarga(harga_hp);
        
        //output
        System.out.println("======================================");
        System.out.println("DAFTAR HARGA PONSEL DAN SPESIFIKASINYA");
        System.out.println("======================================");
        System.out.println("Merk HP = "+hp.getMerk());
        System.out.println("Merk HP = "+hp.getTipe());
        System.out.println("Merk HP = "+hp.getWarna());
        System.out.println("Harga HP sebelum diskon = Rp "+hp.getHarga());
        hp.keterangan();
    }
}
