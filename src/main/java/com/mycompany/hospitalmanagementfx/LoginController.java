package com.mycompany.hospitalmanagementfx;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField txtUsername;
    @FXML
    private TextField txtPassword;

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        if (username.equals("admin") && password.equals("123")) {
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Thông báo");
            alert.setHeaderText(null);
            alert.setContentText("Đăng nhập thành công!");
            alert.showAndWait();

        } else {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Lỗi đăng nhập");
            alert.setHeaderText(null);
            alert.setContentText("Sai tài khoản hoặc mật khẩu!\nVui lòng kiểm tra lại.");
            alert.showAndWait();
        }
    }

    @FXML
    private void registerClick(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(App.class.getResource("register.fxml"));
            Stage registerStage = new Stage();
            registerStage.setScene(new Scene(root));
            registerStage.getIcons().add(new Image(getClass().getResourceAsStream("/com/mycompany/hospitalmanagementfx/icon/logo-hvktmm.png")));
            registerStage.setTitle("Đăng ký tài khoản mới");
            registerStage.setResizable(false);
            registerStage.centerOnScreen();
            registerStage.show();
            Stage loginStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            loginStage.close();

        } catch (IOException e) {
            System.out.println("Lỗi mở cửa sổ đăng ký!");
            e.printStackTrace();
        }
    }
}
