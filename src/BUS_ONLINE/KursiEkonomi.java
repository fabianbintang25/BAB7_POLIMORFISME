/*
 * Tugas 7 - Polimorfisme Casting
 * KursiEkonomi: subclass dari KursiModel
 */
package BUS_ONLINE;

public class KursiEkonomi extends KursiModel {

    private boolean adaFasilitas;

    public KursiEkonomi(String nomorKursi, double harga) {
        super(nomorKursi, "Ekonomi", harga);
        this.adaFasilitas = false;
    }

    public boolean isAdaFasilitas() {
        return adaFasilitas;
    }

    public void setAdaFasilitas(boolean adaFasilitas) {
        this.adaFasilitas = adaFasilitas;
    }

    public String infoDasar() {
        return "Kursi Ekonomi " + nomorKursi + " | Fasilitas Snack: " + (adaFasilitas ? "Ya" : "Tidak");
    }

    @Override
    public double hitungTotalHarga(int jumlahTiket) {
        // Kelas ekonomi: harga normal tanpa biaya tambahan
        return this.hargaKursi * jumlahTiket;
    }

    @Override
    public String toString() {
        return "KursiEkonomi{nomor=" + nomorKursi
             + ", kelas=" + kelasBus
             + ", harga=Rp" + String.format("%.0f", hargaKursi) + "}";
    }
}
