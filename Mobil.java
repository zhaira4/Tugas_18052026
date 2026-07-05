/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum_18052026;

/**
 *
 * @author acer
 */
public class Mobil extends Transportasi {

    public Mobil(String nama, String tujuan) {
        super(nama, tujuan);
    }

    @Override
    public void biayaPerjalanan() {
        System.out.println("Transportasi Mobil");
        System.out.println("Nama Penumpang : " + nama);
        System.out.println("Tujuan : " + tujuan);
        System.out.println("Biaya perjalanan : Rp 50000");
    }
}