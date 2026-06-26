/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nhd.uitls.themes;

import com.nhd.englishquizapp.App;

/**
 *
 * @author admin
 */
public class DarkFactory extends ThemeAbstractFactory{

    @Override
    public String getStyleSheet() {
        return App.class.getResource("DarkTheme.css").toExternalForm();
    }
    
}
