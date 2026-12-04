package com.proyecto.controllers;

import com.proyecto.App;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class WelcomeScreenController {
    @FXML private Button btnSignup;
    @FXML private Button btnEnter;
    @FXML private Button btnLogin;

    @FXML public void login(){
        App.newScene("Login");
    }

    @FXML public void signup(){
        App.newScene("Signup");
    }
    
}
