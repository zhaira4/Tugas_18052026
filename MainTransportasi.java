/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Pratikum_18052026;

/**
 *
 * @author acer
 */
public class MainTransportasi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Transportasi transportasi = null;

        System.out.println("----Sistem Transportasi Online-----");

        System.out.print("Masukkan nama penumpang = ");
        String nama = scanner.nextLine();

        System.out.print("Masukkan tujuan = ");
        String tujuan = scanner.nextLine();

        System.out.println("Pilih jenis transportasi : ");
        System.out.println("1. Mobil");
        System.out.println("2. Motor");
        System.out.println("3. Bis");
        System.out.println("4. Kereta");
        System.out.print("Pilihan transportasi Anda (1/2/3/4) : ");
        int pilihan = scanner.nextInt();

        switch (pilihan) {
            case 1:
                System.out.println("Transportasi Mobil");
                transportasi = new Mobil(nama, tujuan);
                break;

            case 2:
                System.out.println("Transportasi Motor");
                transportasi = new Motor(nama, tujuan);
                break;

            case 3:
                System.out.println("Transportasi Bis");
                transportasi = new Bis(nama, tujuan);
                break;

            case 4:
                System.out.println("Transportasi Kereta");
                transportasi = new Kereta(nama, tujuan);
                break;

            default:
                System.out.println("Pilihan tidak tersedia");
        }

        if (transportasi != null) {
            transportasi.biayaPerjalanan();
        }
    }
    }
    
}
