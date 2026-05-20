/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.hospitalmanagementfx;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author chitrung
 */
public class RegisterController implements Initializable {

    @FXML
    private TextField txtUsername;
    @FXML
    private TextField txtPassword;
    @FXML
    private TextField txtID;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void handleRegister(ActionEvent event) {
    }

    @FXML
    private void loginClick(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(App.class.getResource("login.fxml"));
            Stage loginStage = new Stage();
            loginStage.getIcons().add(new Image(getClass().getResourceAsStream("/com/mycompany/hospitalmanagementfx/icon/logo-hvktmm.png")));
            loginStage.setScene(new Scene(root));
            loginStage.setTitle("Hệ thống Quản lý Bệnh viện - Đăng nhập");
            loginStage.setResizable(false);
            loginStage.centerOnScreen();
            loginStage.show();
            Stage registerStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            registerStage.close();

        } catch (IOException e) {
            System.out.println("Lỗi mở cửa sổ đăng nhập");
            e.printStackTrace();
        }
    }

}
