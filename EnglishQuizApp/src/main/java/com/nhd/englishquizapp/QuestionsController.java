/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.nhd.englishquizapp;

import com.nhd.pojo.Category;
import com.nhd.services.CategoryServices;
import com.nhd.uitls.MyConnectionSingleton;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;

/**
 * FXML Controller class
 *
 * @author admin
 */
public class QuestionsController implements Initializable {
    @FXML private ComboBox<Category> cbCates;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        CategoryServices s = new CategoryServices();
        try {
            this.cbCates.setItems(FXCollections.observableList(s.getCates()));
//        try {
// B1 -> Nạp driver
//            Class.forName("com.mysql.cj.jdbc.Driver");

// B2 -> Mở kết nối
//            Connection conn = MyConnectionSingleton.getInstance().connect();

// B3 -> Thực thi truy vấn
//            String sql = "SELECT * FROM category";
//            Statement stm = conn.createStatement();
//            ResultSet rs = stm.executeQuery(sql);
//            while (rs.next()) {                
//                int id = rs.getInt("id");
//                String name = rs.getString("name");
//                
//                System.err.printf("%d - %s\n", id, name);
//            }

// B4 -> Đóng kết nối
//            conn.close();
//        } catch (/*ClassNotFoundException | */SQLException ex) {
//            ex.printStackTrace();
//        }
        } catch (SQLException ex) {
            Logger.getLogger(QuestionsController.class.getName()).log(Level.SEVERE, null, ex);
        }

    }    
    
}
