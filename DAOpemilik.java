/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.List;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author Lab Informatika
 */
public class DAOpemilik implements InterfaceDAOpemilik{

    @Override
    public void insert(ModelPemilik pemilik) {
        try{
            String query = "INSERT INTO penitipan (nama_pemilik, nama_kucing, nomor_telepon, lama_penitipan, biaya) VALUES (?, ?, ?, ?, ?);";
            
            PreparedStatement statement;
            statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, pemilik.getNama_pemilik());
            statement.setString(2, pemilik.getNama_kucing());
            statement.setString(3, pemilik.getNomor_telepon());
            statement.setInt(4, pemilik.getLama_penitipan());
            statement.setInt(5, pemilik.totalBiaya(pemilik.getLama_penitipan()));
            
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("input gagal: " + e.getLocalizedMessage());
        }
    }

    @Override
    public void update(ModelPemilik pemilik) {
        try{
            String query = "UPDATE penitipan SET nama_pemilik=?, nama_kucing=?, nomor_telepon=?, lama_penitipan=?, biaya=? WHERE id=?;";

            PreparedStatement statement;
            statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, pemilik.getNama_pemilik());
            statement.setString(2, pemilik.getNama_kucing());
            statement.setString(3, pemilik.getNomor_telepon());
            statement.setInt(4, pemilik.getLama_penitipan());
            statement.setInt(5, pemilik.totalBiaya(pemilik.getLama_penitipan()));
            statement.setInt(6, pemilik.getId());
            
            statement.executeUpdate();
            statement.close();        
        } catch (SQLException e) {
            System.out.println("update gagal: " + e.getLocalizedMessage());
        }
    }

    @Override
    public void delete(int id) {
        try{
            String query = "DELETE from penitipan WHERE id=?;";
            
            PreparedStatement statement;
            statement = Connector.Connect().prepareCall(query);
            statement.setInt(1, id);
        } catch (SQLException e) {
            System.out.println("hapus gagal: " + e.getLocalizedMessage());
        }
    }

    @Override
    public List<ModelPemilik> getAll() {
        List<ModelPemilik> listPemilik = null;
        try {
            listPemilik = new ArrayList<>();
            
            Statement statement = Connector.Connect().createStatement();
            String query = "SELECT * FROM penitipan;";
            
            ResultSet resultSet = statement.executeQuery(query);
            
            while (resultSet.next()) {                
                ModelPemilik pemilik = new ModelPemilik();
                
                pemilik.setId(resultSet.getInt("id"));
                pemilik.setNama_pemilik(resultSet.getString("nama_pemilik"));
                pemilik.setNama_kucing(resultSet.getString("nama_kucing"));
                pemilik.setNomor_telepon(resultSet.getString("nomor_telepon"));
                pemilik.setLama_penitipan(resultSet.getInt("lama_penitipan"));
                pemilik.setBiaya(resultSet.getInt("biaya"));
                
                listPemilik.add(pemilik);
                
                statement.close();
            }
        } catch (SQLException e) {
            System.out.println("error saat mengambil data: " + e.getLocalizedMessage());
        }
        return listPemilik;
    }
}
