/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB4.Enkapsulasi;

public class PemesananKursi {

    private String kodeBooking;
    private DataPenumpang penumpang;
    private KursiModel kursi;
    private String kotaTujuan;
    double totalBayar;

    public PemesananKursi(String kodeBooking, DataPenumpang penumpang,
                          KursiModel kursi, String kotaTujuan) {
        this.kodeBooking = kodeBooking;
        this.penumpang = penumpang;
        this.kursi = kursi;
        this.kotaTujuan = kotaTujuan;
        this.totalBayar = kursi.getHargaKursi();
        kursi.setStatusTerpesan(true);
    }

    public String getKodeBooking() { return kodeBooking; }
    public void setKodeBooking(String kodeBooking) {
        this.kodeBooking = kodeBooking;
    }

    public DataPenumpang getPenumpang() { return penumpang; }
    public void setPenumpang(DataPenumpang penumpang) {
        this.penumpang = penumpang;
    }

    public KursiModel getKursi() { return kursi; }
    public void setKursi(KursiModel kursi) { this.kursi = kursi; }

    public String getKotaTujuan() { return kotaTujuan; }
    public void setKotaTujuan(String kotaTujuan) {
        this.kotaTujuan = kotaTujuan;
    }

    public String cetakStruk() {
        return "====== STRUK PEMESANAN ======\n" +
               "Kode Booking  : " + kodeBooking + "\n" +
               "Nama          : " + penumpang.getNamaLengkap() + "\n" +
               "No. Identitas : " + penumpang.getNomorIdentitas() + "\n" +
               "No. Telepon   : " + penumpang.getNomorTelepon() + "\n" +
               "Kota Asal     : " + penumpang.kotaAsal + "\n" +
               "Kota Tujuan   : " + kotaTujuan + "\n" +
               "Nomor Kursi   : " + kursi.getNomorKursi() + "\n" +
               "Kelas Bus     : " + kursi.getKelasBus() + "\n" +
               String.format("Total Bayar   : Rp %.0f%n", totalBayar) +
               "=============================";
    }
}

