package com.proyecto.controllers;

import com.proyecto.App;
import com.proyecto.dao.AccountsDAO;
import com.proyecto.models.Account;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class LoginController{
    @FXML private TextField usrEmail;
    @FXML private TextField usrPsswrd;
    @FXML private TextField inCode;
    String code = "N/A";
    Account acc;

    @FXML public void checkInfo(){
        if(usrEmail.getText().contains("@bancaite")) {
            acc = AccountsDAO.getAdmin(usrEmail.getText());
        }else{
            acc = AccountsDAO.findByMail(usrEmail.getText());
        }
        if(acc == null){
            App.alert("Boo! Un fantasma~", "La cuenta que ingresaste no existe. Intenta creando una nueva.");
            return;
        }else if (!acc.getPassword().equals(usrPsswrd.getText())) {
            App.alert("Hmm... No lo sé Rick", "La contraseña que ingresaste es incorrecta. Revisala e inteta de nuevo. A menos que no sea tu cuenta, tun! tun! tun!");
        }
        code = App.genCode();
        App.alert(usrEmail.getText(), "Tu codigo es: " + code + "\nEsta es una prueba representativa de códigos dinámicos.");
    }

    @FXML public void checkCode(){
        if(!code.equals(inCode.getText())){
            App.alert("Errr! Ese no", "El codigo que ingresaste no coincide");
            return;
        }
        App.currentAcc = acc;
        if(acc.getEmail().contains("@bancaite")){
            App.newScene("LoggedAdmin");
        }else{
            App.newScene("LoggedScreen");
        }
    }

    @FXML public void goBack(){
        App.newScene("Welcome");
    }
}