/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum_18052026;

/**
 *
 * @author acer
 */
public class KaryawanTetap {

    KaryawanTetap(String nama, double gajiTetap) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    public class Bis extends Transportasi {

    public Bis(String nama, String tujuan) {
        super(nama, tujuan);
    }

    @Override
    public void biayaPerjalanan() {
        System.out.println("Transportasi Bis");
        System.out.println("Nama Penumpang : " + nama);
        System.out.println("Tujuan : " + tujuan);
        System.out.println("Biaya perjalanan : Rp 15000");
    }
}
    
}
