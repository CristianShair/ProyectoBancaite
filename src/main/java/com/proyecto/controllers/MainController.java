package com.proyecto.controllers;

import javafx.scene.control.Alert;

public class MainController {
    
    public void saludar(){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Test");
        alert.setContentText("Hola");
        alert.showAndWait();
    }
}
