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
        Account emailCheck = AccountsDAO.findByMail(usrEmail.getText());
        if(usrName.getText().trim().isEmpty()){
            App.alert("¿Quién?", "El campo de nombre no puede estar vacío.");
            return;
        }
        if(usrName.getText().trim().length() < 3 || usrName.getText().trim().length() > 20){
            App.alert("Eres de Taumatawhakatagihangako...", "El nombre no puede ser muy largo o muy corto");
            return;
        }
        if(!usrName.getText().trim().matches(userCheck)){
            App.alert("KOMO?", "El nombre (" + usrName.getText().trim() + ") no puede contener espacios, números o caracteres especiales.");
            return;
        }
        if(!usrSurname.getText().trim().matches(userCheck)){
            App.alert("KOMO?", "El apellido (" + usrSurname.getText().trim() + ") no puede contener espacios, números o caracteres especiales.");
            return;
        }
        if(Integer.parseInt(usrAge.getText()) < 18){
            App.alert("Y tus papis?", "Tienes que ser mayor de edad para poder registrarte.");
            return;
        }
        if(!usrEmail.getText().trim().contains("@") || !usrEmail.getText().trim().contains(".com")){
            App.alert("¿Tienes más de 40?", "El correo " + usrEmail.getText().trim() + " no es válido");
            return;
        }
        if(!usrPNumber.getText().matches(phoneCheck)){
            App.alert("El número de telefono creo que es un número", "El numero de telefono no es válido.");
            return;
        }
        if(!usrPassword.getText().equals(usrConfPassword.getText())){
            App.alert("No se precen en nadita", "Las contraseñas no coinciden");
            return;
        }
        if(emailCheck != null){
            App.alert("CJ? Ohhhh", "Este correo ya está registrado.");
            return;
        }

        Account acc = new Account(usrName.getText().trim(), usrSurname.getText().trim(), Integer.parseInt(usrAge.getText()), usrEmail.getText().trim(), usrPassword.getText().trim(), usrPNumber.getText().trim());
        if(AccountsDAO.insertNewAccount(acc)){
            App.alert("Success", "Signed in succefully");
            App.newScene("Login"); 
        } else {
            App.alert("Oops!", "No se pudo registrar la cuenta.");
        }
    }
}
