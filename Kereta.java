/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum_18052026;

/**
 *
 * @author acer
 */
public class Kereta {
    public class Kereta extends Transportasi {

    public Kereta(String nama, String tujuan) {
        super(nama, tujuan);
    }

    @Override
    public void biayaPerjalanan() {
        System.out.println("Transportasi Kereta");
        System.out.println("Nama Penumpang : " + nama);
        System.out.println("Tujuan : " + tujuan);
        System.out.println("Biaya perjalanan : Rp 35000");
    }
}
    
}
