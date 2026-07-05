/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum_18052026;

/**
 *
 * @author acer
 */
public class KarayawanKontrak {
    public class KaryawanKontrak extends Karyawan {
    private int jamKerja;

    public KaryawanKontrak(String nama, double gaji, int jamKerja) {
        super(nama, gaji);
        this.jamKerja = jamKerja;
    }

    @Override
    public void hitungGaji() {
        double total = gaji * jamKerja;

        System.out.println("Karyawan Kontrak");
        System.out.println("Nama Karyawan : " + nama);
        System.out.println("Gaji per jam : " + gaji);
        System.out.println("Jam kerja : " + jamKerja);
        System.out.println("Total Gaji : " + total);
    }
}
    
}
