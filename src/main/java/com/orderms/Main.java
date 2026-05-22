package com.orderms;

import com.orderms.utils.Navigator;

import javafx.application.Application;

import javafx.stage.Stage;

public class Main

        extends Application {

    @Override

    public void start(

            Stage stage

    ){

        Navigator.open(

                stage,

                "login.fxml"

        );

        stage.setTitle(

                "Order Management System"

        );

        stage.show();

    }

    public static void main(

            String[] args

    ){

        launch();

    }

}