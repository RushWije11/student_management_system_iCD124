package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginPageController {

        public Button btnlogin;
        public TextField txtUsername;
        public TextField txtPassword;

        Stage dashboardStage = new Stage();

        public void btnloginonAction(ActionEvent actionEvent) {
            if(txtUsername.getText().equals("admin") && txtPassword.getText().equals("admin123")){
                try {
                    dashboardStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/View/dashboard.fxml"))));
                } catch (IOException e) {
                    throw new RuntimeException(String.valueOf(e));
                }
                ((Stage) btnlogin.getScene().getWindow()).close();
                dashboardStage.show();


                } else {
                    new Alert(Alert.AlertType.ERROR, "Username or password is wrong").show();
                }
        }
        public void forgotPasswordOnAction(ActionEvent actionEvent) {
            new Alert(Alert.AlertType.INFORMATION, "Please contact the admin").show();
        }
}
