/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lab Informatika
 */
public class ModelTable extends AbstractTableModel{
    List <ModelPemilik> daftarPemilik;
    
    String namaKolom[] = {"id", "nama_pemilik", "nama_kucing", "nomor_telepon", "lama_penitipan", "biaya"};
    
    public ModelTable(List<ModelPemilik> daftarPemilik){
        this.daftarPemilik = daftarPemilik;
    }
    
    @Override
    public int getRowCount(){
        return daftarPemilik.size();
    }

    @Override
    public int getColumnCount() {
        return namaKolom.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            case 0:
                return daftarPemilik.get(rowIndex).getId();
            case 1:
                return daftarPemilik.get(rowIndex).getNama_pemilik();
            case 2:
                return daftarPemilik.get(rowIndex).getNama_kucing();
            case 3:
                return daftarPemilik.get(rowIndex).getNomor_telepon();
            case 4:
                return daftarPemilik.get(rowIndex).getLama_penitipan();
            case 5:
                return daftarPemilik.get(rowIndex).getBiaya();
            default:
                return null;
        }
    }
}
