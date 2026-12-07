package com.proyecto.controllers;

import com.proyecto.App;
import com.proyecto.dao.MovementaDAO;
import com.proyecto.models.Account;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MvntController{
    Account acc = App.currentAcc;
    @FXML private TextField mvnAmmount;
    @FXML private Label currentBalance;
    
    @FXML public void initialize(){
        currentBalance.setText(String.valueOf(acc.getBalance()));
    }

    @FXML public void deposit(){
        int ammount = Integer.parseInt(mvnAmmount.getText());
        if(ammount > 0){ 
            if(MovementaDAO.newDeposit(acc.getId(), ammount + acc.getBalance(), ammount)){
                acc.setBalance(ammount + acc.getBalance());
                App.newScene("Movement");
            }
        }else{
            App.alert("0 + 0 = Uhhhhh", "No se pueden depositar valores menores a 1. Hace sentido");
        }
    }

    @FXML public void withdraw(){
        int ammount = Integer.parseInt(mvnAmmount.getText());
        if(acc.getBalance() < 1){
            App.alert("Mira! Una mosca", "No puedes retirar si aun no tienes nada, jeje...");
            return;
        }
        if(acc.getBalance() < ammount) {
            App.alert("Ey, algo no cuadra", "No puedes retirar más de lo que tienes, no estás hackeando nada.");
            return;
        }
        if(ammount < 0){
            App.alert("Em, Si- este... que?", "No puedes retirar un valor negativo o nada. Creo que eso es un depósito.");
            return;
        }
        MovementaDAO.newWithdraw(acc.getId(), acc.getBalance() - ammount, ammount);
        acc.setBalance(acc.getBalance() - ammount);
        App.newScene("Movement");
    }

    @FXML public void goBack(){
        App.newScene("LoggedScreen");
    }
}