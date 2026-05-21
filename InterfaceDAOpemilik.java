/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Model;

import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public interface InterfaceDAOpemilik {
    public void insert(ModelPemilik pemilik);
    public void update(ModelPemilik pemilik);
    public void delete(int id);
    public List<ModelPemilik> getAll();
}
