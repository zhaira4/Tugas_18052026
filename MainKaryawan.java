/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Pratikum_18052026;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class MainKaryawan {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        Karyawan karyawan = null;

        System.out.println("----Sistem Penggajian Karyawan-----");

        System.out.print("Masukkan nama karyawan = ");
        String nama = scanner.nextLine();

        System.out.println("Pilih jenis karyawan : ");
        System.out.println("1. Karyawan Tetap");
        System.out.println("2. Karyawan Kontrak");
        System.out.print("Pilihan anda (1/2) : ");
        int pilihan = scanner.nextInt();

        switch (pilihan) {
            case 1:
                System.out.print("Masukkan gaji bulanan = ");
                double gajiTetap = scanner.nextDouble();
                karyawan = new KaryawanTetap(nama, gajiTetap);
                break;

            case 2:
                System.out.print("Masukkan gaji per jam = ");
                double gajiKontrak = scanner.nextDouble();

                System.out.print("Masukkan jumlah jam kerja = ");
                int jam = scanner.nextInt();

                karyawan = new KaryawanKontrak(nama, gajiKontrak, jam);
                break;

            default:
                System.out.println("Pilihan tidak tersedia");
        }

        if (karyawan != null) {
            karyawan.hitungGaji();
        }
    }
    }
    

