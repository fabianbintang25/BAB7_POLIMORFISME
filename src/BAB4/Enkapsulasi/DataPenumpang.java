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
}

