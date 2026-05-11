/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS_ONLINE;

public abstract class KursiModel {

    protected String nomorKursi;
    protected String kelasBus;
    protected double hargaKursi;
    private boolean statusTerpesan;
    private boolean tersedia;

    public KursiModel(String nomorKursi, String kelasBus, double hargaKursi) {
        this.nomorKursi = nomorKursi;
        this.kelasBus = kelasBus;
        this.hargaKursi = hargaKursi;
        this.statusTerpesan = false;
    }

    public String getNomorKursi() { return nomorKursi; }
    public void setNomorKursi(String nomorKursi) { this.nomorKursi = nomorKursi; }

    public String getKelasBus() { return kelasBus; }
    public void setKelasBus(String kelasBus) { this.kelasBus = kelasBus; }

    public double getHargaKursi() { return hargaKursi; }
    public void setHargaKursi(double hargaKursi) { this.hargaKursi = hargaKursi; }

    public boolean isStatusTerpesan() { return statusTerpesan; }
    public void setStatusTerpesan(boolean statusTerpesan) {
        this.statusTerpesan = statusTerpesan;
    }

    public String getInfoKursi() {
        return "Kursi " + nomorKursi + " | Kelas: " + kelasBus +
               " | Harga: Rp " + String.format("%.0f", hargaKursi) +
               " | Status: " + (statusTerpesan ? "Terpesan" : "Tersedia");
    }
    // ===== OVERLOADING: cekStatus() =====

public String cekStatus() {
    return "Kursi " + nomorKursi + " [" + kelasBus + "]: "
         + (tersedia ? "Tersedia" : "Sudah Dipesan");
}

public String cekStatus(boolean showKelas) {
    if (showKelas) {
        return cekStatus();
    }
    return "Kursi " + nomorKursi + ": " + (tersedia ? "Tersedia" : "Sudah Dipesan");
}

public String cekStatus(String info) {
    return cekStatus() + " | " + info;
}

// ===== OVERRIDING: toString() dari Object =====
@Override
public String toString() {
    return "KursiModel{nomor=" + nomorKursi
         + ", kelas=" + kelasBus
         + ", status=" + (tersedia ? "Tersedia" : "Dipesan") + "}";
}
public abstract double hitungTotalHarga(int jumlahTiket);
}

