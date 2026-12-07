package com.proyecto.controllers;

import com.proyecto.App;
import com.proyecto.dao.AccountsDAO;
import com.proyecto.models.Account;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AccDetailsController{
    @FXML private TextField purgeConfirm;
    @FXML private Label dataDisplay;
    Account sAcc = App.selectedAcc;
    String code;

    @FXML public void initialize(){
    dataDisplay.setText(sAcc.getData());
    }

    @FXML public void updateField(){
        App.newScene("UpdateField");
    }

    @FXML public void purgeAcc(){
        code = App.genCode();
        App.alert("Alto!", "Esta es una acción definitiva e irreversible. Si estás seguro/a, ingresa el siguiente código: " + code);
    }

    @FXML public void confirmPurge(){
        if(purgeConfirm.getText().matches(code)){
            AccountsDAO.purgeAcc(sAcc.getId());
            App.newScene("LoggedAdmin");
        }else{
            App.alert("Nop", "El codigo que ingresaste no es el correcto");
        }
    }

    @FXML public void goBack(){
        App.newScene("LoggedAdmin");
    }
}