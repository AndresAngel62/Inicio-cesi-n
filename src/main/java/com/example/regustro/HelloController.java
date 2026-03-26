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
    @FXML private TextField contraseña;

    @FXML
    public void Comprovar(){
        nombre.setText(nombre.getText());
        double con= Double.parseDouble(nombre.getText());



    }




}

