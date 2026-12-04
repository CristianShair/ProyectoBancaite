package com.proyecto.controllers;

import com.proyecto.App;
import com.proyecto.dao.AccountsDAO;
import com.proyecto.models.Account;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class SignupController {
    @FXML private TextField usrName;
    @FXML private TextField usrSurname;
    @FXML private TextField usrAge;
    @FXML private TextField usrEmail;
    @FXML private TextField usrPassword;
    @FXML private TextField usrConfPassword;
    @FXML private TextField usrPNumber;

    @FXML public void goBack(){
        App.newScene("Welcome");
    }

    @FXML public void loginCheckout(){
        String phoneCheck = "^[0-9]+$";
        String userCheck = "^[a-zA-ZñÑáéíóúÁÉÍÓÚ]+$";
        try{
            if(usrName.getText().trim().isEmpty()) throw new IllegalArgumentException("El campo de nombre no puede estar vacío.");

            if(usrName.getText().trim().length() < 3 || usrName.getText().trim().length() > 25) throw new IllegalArgumentException("El nombre que ingresaste (" + usrName.getText().trim() + ") es muy largo o muy corto.");

            if(!usrName.getText().trim().matches(userCheck)) throw new IllegalArgumentException("El nombre (" + usrName.getText().trim() + ") no puede contener espacios, números o caracteres especiales.");

            if(!usrSurname.getText().trim().matches(userCheck)) throw new IllegalArgumentException("El apellido (" + usrSurname.getText().trim() + ") no puede contener espacios, números o caracteres especiales.");

            if(Integer.parseInt(usrAge.getText()) < 18) throw new IllegalArgumentException("Tienes que ser mayor de edad para poder registrarte.");

            if(!usrEmail.getText().trim().contains("@gmail") || !usrEmail.getText().trim().contains(".com")) throw new IllegalArgumentException("El correo " + usrEmail.getText().trim() + " no es válido");

            if(!usrPNumber.getText().matches(phoneCheck)) throw new IllegalArgumentException("El numero de telefono no es válido.");

            if(!usrPassword.getText().equals(usrConfPassword.getText())) throw new IllegalArgumentException("Las contraseñas no coinciden");

        } catch (Exception e){
            App.alert("Error", e.getMessage());
        }

        Account acc = new Account(usrName.getText(), usrSurname.getText(), Integer.parseInt(usrAge.getText()), usrEmail.getText(), usrPassword.getText(), usrPNumber.getText());

        boolean success = AccountsDAO.insertNewAccount(acc);

        if(success){
            App.alert("Success", "Signed in succefully");   
        } else {
            App.alert("Error", "No se pudo registrar la cuenta.");
        }
    }
}
