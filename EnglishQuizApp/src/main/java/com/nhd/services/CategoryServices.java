/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nhd.services;

import com.nhd.pojo.Category;
import com.nhd.uitls.MyConnectionSingleton;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 */
public class CategoryServices {

    public List<Category> getCates() throws SQLException {
        // B2 -> Thực thi truy vấn
        Connection conn = MyConnectionSingleton.getInstance().connect();

        // B3 -> Thực thi truy vấn
        String sql = "SELECT * FROM category";
        Statement stm = conn.createStatement();
        ResultSet rs = stm.executeQuery(sql);
        
        List<Category> cates = new ArrayList<>();
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");

            cates.add(new Category(id,name));
        }
        
        return cates;
    }
}
