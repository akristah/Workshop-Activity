package com.orderms.controllers;

import com.orderms.models.Order;
import com.orderms.services.OrderService;
import com.orderms.utils.Navigator;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections; // FIXED IMPORT
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class OrdersController {

    @FXML private TextField search;
    @FXML private TableView<Order> table;

    @FXML private TableColumn<Order, Long> colId;
    @FXML private TableColumn<Order, String> colCustomer;
    @FXML private TableColumn<Order, String> colProduct;
    @FXML private TableColumn<Order, Integer> colQty;
    @FXML private TableColumn<Order, Double> colPrice;
    @FXML private TableColumn<Order, String> colStatus;

    // =========================
    // INIT
    // =========================
    @FXML
    public void initialize() {

        colId.setCellValueFactory(d ->
                new SimpleLongProperty(d.getValue().getId()).asObject()
        );

        colCustomer.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getCustomer())
        );

        colProduct.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getProduct())
        );

        colQty.setCellValueFactory(d ->
                new SimpleIntegerProperty(d.getValue().getQuantity()).asObject()
        );

        colPrice.setCellValueFactory(d ->
                new SimpleDoubleProperty(d.getValue().getPrice()).asObject()
        );

        colStatus.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getStatus())
        );

        refresh();
    }

    // =========================
    // REFRESH TABLE
    // =========================
    private void refresh() {

        table.setItems(

                FXCollections.observableArrayList(

                        OrderService.getAll()

                )

        );

        table.refresh();
    }

    // =========================
    // ADD ORDER
    // =========================
    @FXML
    public void add() {

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Add Order");

        TextField customer = new TextField();
        customer.setPromptText("Customer");

        TextField product = new TextField();
        product.setPromptText("Product");

        TextField qty = new TextField();
        qty.setPromptText("Quantity");

        TextField price = new TextField();
        price.setPromptText("Price");

        ComboBox<String> status = new ComboBox<>();
        status.getItems().addAll("Pending", "Processing", "Completed");
        status.setValue("Pending");

        VBox box = new VBox(10, customer, product, qty, price, status);
        dialog.getDialogPane().setContent(box);

        dialog.getDialogPane().getButtonTypes().addAll(
                ButtonType.OK,
                ButtonType.CANCEL
        );

        dialog.showAndWait().ifPresent(result -> {

            if (result == ButtonType.OK) {

                double parsedPrice = Double.parseDouble(
                        price.getText().replace(",", "").trim()
                );

                OrderService.add(
                        customer.getText(),
                        product.getText(),
                        Integer.parseInt(qty.getText().trim()),
                        parsedPrice,
                        status.getValue()
                );

                refresh();
            }
        });
    }

    // =========================
    // BACK
    // =========================
    @FXML
    public void back(ActionEvent event) {

        Stage stage = (Stage) table.getScene().getWindow();

        Navigator.open(stage, "dashboard.fxml");
    }

    // =========================
    // SEARCH
    // =========================
    @FXML
    public void searchOrders() {

        String keyword =

                search
                        .getText()
                        .trim()
                        .toLowerCase();

        if (

                keyword.isEmpty()

        ) {

            refresh();

            return;
        }

        table.setItems(

                FXCollections.observableArrayList(

                        OrderService
                                .getAll()
                                .stream()
                                .filter(

                                        o ->

                                                o.getCustomer()
                                                        .toLowerCase()
                                                        .contains(
                                                                keyword
                                                        )

                                                        ||

                                                        o.getProduct()
                                                                .toLowerCase()
                                                                .contains(
                                                                        keyword
                                                                )

                                )
                                .toList()

                )

        );

    }

    // =========================
    // EDIT
    // =========================
    @FXML
    public void edit() {

        Order selected =

                table
                        .getSelectionModel()
                        .getSelectedItem();

        if (

                selected == null

        ) {

            return;
        }

        Dialog<ButtonType> dialog =

                new Dialog<>();

        dialog.setTitle(

                "Edit Order"

        );

        TextField customer =

                new TextField(

                        selected.getCustomer()

                );

        TextField product =

                new TextField(

                        selected.getProduct()

                );

        TextField quantity =

                new TextField(

                        String.valueOf(

                                selected.getQuantity()

                        )

                );

        TextField price =

                new TextField(

                        String.valueOf(

                                selected.getPrice()

                        )

                );

        ComboBox<String> status =

                new ComboBox<>();

        status
                .getItems()
                .addAll(

                        "Pending",
                        "Processing",
                        "Completed"

                );

        status.setValue(

                selected.getStatus()

        );

        VBox box =

                new VBox(

                        10,

                        customer,
                        product,
                        quantity,
                        price,
                        status

                );

        dialog
                .getDialogPane()
                .setContent(

                        box

                );

        dialog
                .getDialogPane()
                .getButtonTypes()
                .addAll(

                        ButtonType.OK,
                        ButtonType.CANCEL

                );

        dialog.showAndWait()
                .ifPresent(

                        r -> {

                            if (

                                    r == ButtonType.OK

                            ) {

                                OrderService.update(

                                        selected.getId(),

                                        customer.getText(),

                                        product.getText(),

                                        Integer.parseInt(

                                                quantity.getText()

                                        ),

                                        Double.parseDouble(

                                                price.getText()

                                        ),

                                        status.getValue()

                                );

                                refresh();

                            }

                        }

                );

    }

    // =========================
    // DELETE
    // =========================
    @FXML
    public void delete() {

        Order selected =

                table
                        .getSelectionModel()
                        .getSelectedItem();

        if (

                selected == null

        ) {

            return;
        }

        Alert confirm =

                new Alert(

                        Alert.AlertType.CONFIRMATION

                );

        confirm.setHeaderText(

                "Delete order?"

        );

        confirm.showAndWait()
                .ifPresent(

                        r -> {

                            if (

                                    r == ButtonType.OK

                            ) {

                                OrderService.delete(

                                        selected.getId()

                                );

                                refresh();

                            }

                        }

                );

    }
}