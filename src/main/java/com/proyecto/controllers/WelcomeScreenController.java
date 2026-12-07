package com.proyecto.controllers;

import com.proyecto.App;

import javafx.fxml.FXML;

public class WelcomeScreenController {
    @FXML public void login(){
        App.newScene("Login");
    }

    @FXML public void signup(){
        App.newScene("Signup");
    }
    
}
