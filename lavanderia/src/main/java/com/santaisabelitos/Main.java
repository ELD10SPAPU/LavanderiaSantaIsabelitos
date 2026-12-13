package com.santaisabelitos;
import javafx.application.Application;

import com.santaisabelitos.view.PedidoView;

import javafx.stage.Stage;

public class Main extends Application {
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