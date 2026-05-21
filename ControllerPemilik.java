/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.*;
import View.*;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Lab Informatika
 */
public class ControllerPemilik {
    ViewData halamanTable;
    InputData halamanInput;
    EditData halamanEdit;
    InterfaceDAOpemilik daoPemilik;
    List<ModelPemilik> daftarPemilik;
    
    public Integer totalBiaya(Integer lama) {
//        JIKA lama penitipan 2 hari atau kurang, biaya per hari 40000
        if (lama <= 2) {
            return lama * 40000;
        } //        JIKA lama penitipan lebih dari 2 hari
        //        biaya 2 hari pertama = 40000
        //        biaya per hari selanjutnya = 30000
        //        gelo rumus khas bikin sendiri murni pemikiran sendiri tanpa mas gpt
        else {
            return 80000 + (30000 * (lama - 2));
        }
    }
    
    public ControllerPemilik(ViewData halamanTable){
        this.halamanTable = halamanTable;
        this.daoPemilik = new DAOpemilik();
    }
    
    public ControllerPemilik(InputData halamanInput) {
        this.halamanInput = halamanInput;
        this.daoPemilik = new DAOpemilik();
    }
    
    public ControllerPemilik(EditData halamanEdit) {
        this.halamanEdit = halamanEdit;
        this.daoPemilik = new DAOpemilik();
    }
    
    public void showAllPemilik(){
        daftarPemilik = daoPemilik.getAll();
        ModelTable table = new ModelTable(daftarPemilik);
        halamanTable.getTablePemilik().setModel(table);
    }
    
    public void inputBuku(){
        try {
            ModelPemilik pemilikBaru = new ModelPemilik();
            
            String nama_pemilik = halamanInput.getInputPemilik();
            String nama_kucing = halamanInput.getInputKucing();
            String nomor_telepon = halamanInput.getInputNoTelp();
            Integer lama_penitipan = halamanInput.getInputLama();
            
            if ("".equals(nama_pemilik) || "".equals(nama_kucing) || "".equals(nomor_telepon) || "".equals(lama_penitipan)) {
                throw new Exception("SALAH SATU DATA TIDAK BOLEH KOSONG!!!!!!!!!!!");
            }
            
            Integer biaya = totalBiaya(halamanInput.getInputLama());
            
            pemilikBaru.setNama_pemilik(nama_pemilik);
            pemilikBaru.setNama_kucing(nama_kucing);
            pemilikBaru.setNomor_telepon(nomor_telepon);
            pemilikBaru.setLama_penitipan(lama_penitipan);
            pemilikBaru.setBiaya(biaya);
            
            daoPemilik.insert(pemilikBaru);
            
            JOptionPane.showMessageDialog(null, "data baru berhasil ditambahkan!");
            
            halamanInput.dispose();
            new ViewData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "error menambahkan data: " + e.getMessage());
        }
    }
    
    public void editBuku(int id){
        try {
            ModelPemilik pemilikYangMauDiedit = new ModelPemilik();
            
            String nama_pemilik = halamanEdit.getInputPemilik();
            String nama_kucing = halamanEdit.getInputKucing();
            String nomor_telepon = halamanEdit.getInputNoTelp();
            Integer lama_penitipan = halamanEdit.getInputLama();

            if ("".equals(nama_pemilik) || "".equals(nama_kucing) || "".equals(nomor_telepon) || "".equals(lama_penitipan)) {
                throw new Exception("SALAH SATU DATA TIDAK BOLEH KOSONG!!!!!!!!!!!");
            }
            
            Integer biaya = totalBiaya(halamanEdit.getInputLama());

            pemilikYangMauDiedit.setNama_pemilik(nama_pemilik);
            pemilikYangMauDiedit.setNama_kucing(nama_kucing);
            pemilikYangMauDiedit.setNomor_telepon(nomor_telepon);
            pemilikYangMauDiedit.setLama_penitipan(lama_penitipan);
            pemilikYangMauDiedit.setBiaya(biaya);

            daoPemilik.update(pemilikYangMauDiedit);

            JOptionPane.showMessageDialog(null, "data berhasil diedit!");

            halamanInput.dispose();
            new ViewData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "error mengedit data: " + e.getMessage());
        }
    }
    
    public void deletePemilik(Integer baris){
        Integer id = (int) halamanTable.getTablePemilik().getValueAt(baris, 0);
        String nama = halamanTable.getTablePemilik().getValueAt(baris, 1).toString();
        
        int input = JOptionPane.showConfirmDialog(
            null,
            "Hapus si " + nama + "?",
            "Hapus pemilik kucing",
            JOptionPane.YES_NO_OPTION        
        );
        
        if (input == 0){
            JOptionPane.showMessageDialog(null, nama + " sudah dikick");
            daoPemilik.delete(id);
            showAllPemilik();
        }
    }
}
