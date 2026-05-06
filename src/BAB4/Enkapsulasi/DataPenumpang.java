/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB4.Enkapsulasi;

public class DataPenumpang {

    public String namaLengkap;
    private String nomorIdentitas;
    private String nomorTelepon;
    String kotaAsal;

    public String getNamaLengkap() { return namaLengkap; }
    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getNomorIdentitas() { return nomorIdentitas; }
    public void setNomorIdentitas(String nomorIdentitas) {
        this.nomorIdentitas = nomorIdentitas;
    }

    public String getNomorTelepon() { return nomorTelepon; }
    public void setNomorTelepon(String nomorTelepon) {
        this.nomorTelepon = nomorTelepon;
    }

    String getKotaAsal() { return kotaAsal; }
    void setKotaAsal(String kotaAsal) { this.kotaAsal = kotaAsal; }
    // ===== OVERLOADING: tampilData() =====

public String tampilData() {
    return "Nama: " + namaLengkap + " | KTP: " + nomorIdentitas + " | Telp: " + nomorTelepon;
}

public String tampilData(boolean showKTP) {
    if (showKTP) {
        return tampilData();
    }
    return "Nama: " + namaLengkap + " | Telp: " + nomorTelepon;
}

public String tampilData(String format) {
    if (format.equalsIgnoreCase("lengkap")) {
        return "Nama       : " + namaLengkap + "\n"
             + "No. KTP    : " + nomorIdentitas + "\n"
             + "No. Telepon: " + nomorTelepon;
    }
    return tampilData();
}

// ===== OVERRIDING: toString() dari Object =====
@Override
public String toString() {
    return "DataPenumpang{nama=" + namaLengkap
         + ", ktp=" + nomorIdentitas
         + ", telp=" + nomorTelepon + "}";
}
}

