package com.santaisabelitos;

import com.santaisabelitos.view.PedidoView;

import javafx.application.Application;
import javafx.stage.Stage;

public class lavanderia extends Application{
    @Override 
    public void start(Stage stage){
        PedidoView  vista = new  PedidoView();
        stage.setTitle("Lavandería Santa Isabelitos");
        stage.setScene(vista.crearEscena());
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
