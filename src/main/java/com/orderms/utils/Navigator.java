package com.orderms.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Navigator {

    public static void open(

            Stage stage,

            String view

    ){

        try{

            FXMLLoader loader=

                    new FXMLLoader(

                            Navigator.class

                                    .getResource(

                                            "/views/"
                                                    +view

                                    )

                    );

            Scene scene=

                    new Scene(

                            loader.load()

                    );

            stage.setScene(scene);

        }

        catch(Exception e){

            e.printStackTrace();

        }

    }

}