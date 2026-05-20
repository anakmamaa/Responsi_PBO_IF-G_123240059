/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import config.connector;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import view.LoginView;
import view.MenuView;

/**
 *
 * @author Lab Informatika
 */
public class LoginController {
    connector koneksi = new connector();

    public void login(LoginView view){
        System.out.println("koneksi.conn");
        
        try{
            
            String username = view.txtUsername.getText();
            
            String password = view.txtPassword.getText();
            
            if(username.isEmpty()|| password.isEmpty()){
                JOptionPane.showMessageDialog(null, "Field tidak boleh kosong");
                        
                        return;
            }
            
            String query = "SELECT * FROM users " + "WHERE username=? AND password=?";
            
            PreparedStatement ps = koneksi.conn.prepareStatement(query);
            
            ps.setString(1, username);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                JOptionPane.showMessageDialog(null, "Username atau Password salah");
            }
            
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
