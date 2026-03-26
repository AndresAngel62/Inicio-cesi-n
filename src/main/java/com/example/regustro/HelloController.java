package com.example.regustro;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML private TextField nombre;
    @FXML private TextField contrasena;

    @FXML
    public void Comprovar(){
        nombre.setText(nombre.getText());
        contrasena.setText(contrasena.getText());
        if("admin".equals(nombre.getText()) && "admin123".equals(contrasena.getText())){
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("SegundaVista.fxml"));
                Parent root = loader.load();
                Stage stage = new Stage();
                stage.setTitle("SegundaVista");
                stage.setScene(new Scene(root));
                stage.show();
            }catch (IOException e){e.printStackTrace();}



        }



    }




}

