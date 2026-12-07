package com.proyecto.controllers;

import com.proyecto.App;
import com.proyecto.dao.AccountsDAO;
import com.proyecto.dao.MovementaDAO;
import com.proyecto.models.Account;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class TransferController{
    Account acc = App.currentAcc;
    @FXML private Label currentBalance;
    @FXML private TextField targetAcc;
    @FXML private TextField sentMoney;

    @FXML public void initialize(){
        currentBalance.setText(String.valueOf(acc.getBalance()));
    }

    @FXML public void transfer(){
        App.selectedAcc = AccountsDAO.findByAccNumber(targetAcc.getText());
        int ammount = Integer.parseInt(sentMoney.getText());
        if(MovementaDAO.newTransfer(targetAcc.getText(), ammount)){
            App.alert("Exito", "Se relizó la transferencia con éxito");
            App.newScene("LoggedScreen");
        }
    }

    @FXML public void goBack(){
        App.newScene("LoggedScreen");
    }
}