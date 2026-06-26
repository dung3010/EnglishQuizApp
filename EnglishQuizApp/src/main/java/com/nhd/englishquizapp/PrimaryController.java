package com.nhd.englishquizapp;

import com.nhd.uitls.MyAlertSingleton;
import com.nhd.uitls.MyStageSingleton;
import com.nhd.uitls.themes.DarkFactory;
import com.nhd.uitls.themes.LightFactory;
import com.nhd.uitls.themes.ThemeManager;
import com.nhd.uitls.themes.ThemeType;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;



public class PrimaryController implements Initializable{
    @FXML private ComboBox<ThemeType> cbThemes;
       
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.cbThemes.setItems(FXCollections.observableArrayList(ThemeType.values()));
    }
    
    
    public void manageQuesions(ActionEvent e) {
        MyStageSingleton.getInstance().showStage("questions");
    }
    
    public void practice(ActionEvent e) {
        MyAlertSingleton.getInstance().showMsg("Coming soon 2...");
    }
    
    public void exam(ActionEvent e) {
        MyAlertSingleton.getInstance().showMsg("Coming soon 3...");
    }
    
    public void changeTheme(ActionEvent e) {
        this.cbThemes.getSelectionModel().getSelectedItem().updateTheme(this.cbThemes.getScene());
    }
}
