package com.orderms.controllers;

import com.orderms.services.AuthService;
import com.orderms.utils.Navigator;
import com.orderms.utils.Session;

import javafx.fxml.FXML;

import javafx.scene.control.*;

import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField username;

    @FXML
    private PasswordField password;

    @FXML
    public void login() {

        boolean ok =

                AuthService.login(

                        username.getText(),

                        password.getText()

                );

        if (ok) {

            Session.login(

                    username.getText()

            );

            Navigator.open(

                    (Stage)

                            username
                                    .getScene()
                                    .getWindow(),

                    "dashboard.fxml"

            );

        } else {

            // =========================
            // WRONG PASSWORD ALERT
            // =========================
            Alert alert =

                    new Alert(

                            Alert.AlertType.ERROR

                    );

            alert.setTitle(

                    "Login Failed"

            );

            alert.setHeaderText(

                    "Wrong Username or Password"

            );

            alert.setContentText(

                    "Please try again."

            );

            alert.showAndWait();

        }

    }

}