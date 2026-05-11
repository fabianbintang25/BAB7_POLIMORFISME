/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS_ONLINE;

/**
 *
 * @author FABIAN BINTANG
 */
public class KursiEksekutif extends KursiModel {

    public KursiEksekutif(String nomorKursi, double harga) {
        super(nomorKursi, "Eksekutif", harga);
    }

    @Override
    public double hitungTotalHarga(int jumlahTiket) {
        // Misal: Kelas eksekutif ada biaya tambahan asuransi 5000
        return (this.hargaKursi * jumlahTiket) + 5000;
    }
}
