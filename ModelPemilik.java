/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Lab Informatika
 */
public class ModelPemilik {
    private Integer id, lama_penitipan, biaya;
    private String nama_pemilik, nama_kucing, nomor_telepon;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getLama_penitipan() {
        return lama_penitipan;
    }

    public void setLama_penitipan(Integer lama_penitipan) {
        this.lama_penitipan = lama_penitipan;
    }

    public Integer getBiaya() {
        return biaya;
    }

    public void setBiaya(Integer biaya) {
        this.biaya = biaya;
    }

    public String getNama_pemilik() {
        return nama_pemilik;
    }

    public void setNama_pemilik(String nama_pemilik) {
        this.nama_pemilik = nama_pemilik;
    }

    public String getNama_kucing() {
        return nama_kucing;
    }

    public void setNama_kucing(String nama_kucing) {
        this.nama_kucing = nama_kucing;
    }

    public String getNomor_telepon() {
        return nomor_telepon;
    }

    public void setNomor_telepon(String nomor_telepon) {
        this.nomor_telepon = nomor_telepon;
    }
    
//    semua di atas modal bawaan netbeans auto bikin getter & setter otomatis
    
    public Integer totalBiaya(Integer lama){
//        JIKA lama penitipan 2 hari atau kurang, biaya per hari 40000
        if (lama <= 2) {
            return lama * 40000;
        }
//        JIKA lama penitipan lebih dari 2 hari
//        biaya 2 hari pertama = 40000
//        biaya per hari selanjutnya = 30000
//        gelo rumus khas bikin sendiri murni pemikiran sendiri tanpa mas gpt
        else{
            return 80000 + (30000 * (lama - 2));
        }
    }
}
