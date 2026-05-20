/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import config.connector;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import view.SupllierView;

/**
 *
 * @author Lab Informatika
 */
public class SupplierController {
    connector koneksi = new connector();
    
    public void tampilData(SupplierView view){
        try{
            
            String query = "SELECT * FROM supplier";
             
            Statement st = koneksi.conn.createStatement();
            
            ResultSet rs = st.executeQuery(query);
            
            DefaultTableModel model = (DefaultTableModel) view.tableSupplier.getModel();
            
            model.setRowCount(0);
            
            while(rs.next()){
                
                Object[] data = {
                        rs.getInt("id",)
                        rs.getString("nama"),
                        rs.getString("kontak"),
                        rs.getString("alamat")
                };
                
                model.addRow(data);
            }
            
        } catch (Exception e) {
    
            System.out.println(e.getMessage());
        }
    }
}
