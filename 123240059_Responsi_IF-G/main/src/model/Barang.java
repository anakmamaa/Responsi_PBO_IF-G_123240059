/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import config.connector;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Lab Informatika
 */
public class Barang {
    
    int id;
    String nama;
    String kategori;
    int stok;
    String status;
    
    public getId(){
        return id;
    }
    
    public void setId(int id){
        this.id = id;
    }
    
    public getNama(){
        return nama;
    }
    
    public void setNama(String nama){
        this.nama = nama;
    }
    
    public getKategori(){
        return kategori;
    }
    
    public void setKategori(String kategori){
        this.kategori = kategori;
    }
    
    public getStok(){
        return stok;
    }
    
    public void setStok(int stok){
        this.stok = stok;
    }
    
    public getStatus(){
        return status;
    }
    
    public void setStatus(String status){
        this.status = status;
    }
    
}
