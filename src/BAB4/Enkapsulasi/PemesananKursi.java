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
    // ===== OVERLOADING: cetakStruk() =====
// (versi 1 sudah ada di atas — ini versi 2 dan 3)

public String cetakStruk(double diskon) {
    double total = totalBayar;
    double potongan = total * (diskon / 100);
    double bayar = total - potongan;
    return """
           ======= STRUK PEMESANAN =======
           Kode Booking  : """ + kodeBooking + "\n"
         + "Nama          : " + penumpang.getNamaLengkap() + "\n"
         + "No. Identitas : " + penumpang.getNomorIdentitas() + "\n"
         + "No. Telepon   : " + penumpang.getNomorTelepon() + "\n"
         + "Kota Asal     : " + penumpang.kotaAsal + "\n"
         + "Kota Tujuan   : " + kotaTujuan + "\n"
         + "Nomor Kursi   : " + kursi.getNomorKursi() + "\n"
         + "Kelas Bus     : " + kursi.getKelasBus() + "\n"
         + String.format("Harga Normal  : Rp %.0f\n", total)
         + String.format("Diskon %s%%   : -Rp %.0f\n", (int)diskon, potongan)
         + String.format("Total Bayar   : Rp %.0f\n", bayar)
         + "================================";
}

public String cetakStruk(double diskon, double biayaAdmin) {
    double total = totalBayar;
    double potongan = total * (diskon / 100);
    double bayar = total - potongan + biayaAdmin;
    return """
           ======= STRUK PEMESANAN =======
           Kode Booking  : """ + kodeBooking + "\n"
         + "Nama          : " + penumpang.getNamaLengkap() + "\n"
         + "No. Identitas : " + penumpang.getNomorIdentitas() + "\n"
         + "Kota Asal     : " + penumpang.kotaAsal + "\n"
         + "Kota Tujuan   : " + kotaTujuan + "\n"
         + "Nomor Kursi   : " + kursi.getNomorKursi() + "\n"
         + "Kelas Bus     : " + kursi.getKelasBus() + "\n"
         + String.format("Harga Normal  : Rp %.0f\n", total)
         + String.format("Diskon %s%%   : -Rp %.0f\n", (int)diskon, potongan)
         + String.format("Biaya Admin   : Rp %.0f\n", biayaAdmin)
         + String.format("Total Bayar   : Rp %.0f\n", bayar)
         + "================================";
}

// ===== OVERRIDING: toString() dari Object =====
@Override
public String toString() {
    return "PemesananKursi{kode=" + kodeBooking
         + ", penumpang=" + penumpang.getNamaLengkap()
         + ", kursi=" + kursi.getNomorKursi()
         + ", tujuan=" + kotaTujuan
         + ", total=Rp" + String.format("%.0f", totalBayar) + "}";
}
}

