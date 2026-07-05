/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pratikum_18052026;

/**
 *
 * @author acer
 */
public abstract class Transportasi {
    protected String nama;
    protected String tujuan;

    public Transportasi() {
    }

    public Transportasi(String nama, String tujuan) {
        this.nama = nama;
        this.tujuan = tujuan;
    }

    public abstract void biayaPerjalanan();
}
