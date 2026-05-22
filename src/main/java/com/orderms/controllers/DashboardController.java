package com.orderms.controllers;

import com.orderms.utils.Navigator;
import com.orderms.utils.Session;
import com.orderms.services.OrderService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private Label welcome;

    @FXML
    public void initialize() {
        System.out.println("Total Orders: " + OrderService.getAll().size());

        welcome.setText("Welcome, " + Session.getUser());
    }

    @FXML
    public void logout() {
        Session.logout();

        Stage stage = (Stage) welcome.getScene().getWindow();
        Navigator.open(stage, "login.fxml");
    }

    @FXML
    public void openOrders() {
        Stage stage = (Stage) welcome.getScene().getWindow();
        Navigator.open(stage, "orders.fxml");
    }

    @FXML
    public void openAdmin() {
        Stage stage = (Stage) welcome.getScene().getWindow();
        Navigator.open(stage, "admin.fxml");
    }
}