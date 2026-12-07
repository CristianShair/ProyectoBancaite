package com.proyecto.controllers;

import com.proyecto.App;
import com.proyecto.dao.AccountsDAO;
import com.proyecto.models.Account;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class LoggedAController{
    @FXML private Label adminName;
    @FXML private TextField txtSearch;
    @FXML private ListView<Account> usrList;
    Account acc = App.currentAcc;

    @FXML public void initialize(){
        adminName.setText("Sesión de administrador: " + acc.getName());
        usrList.getItems().setAll(AccountsDAO.getAllAccounts());
        usrList.setOnMouseClicked(e ->{
            Account a = usrList.getSelectionModel().getSelectedItem();
            if(a != null && e.getClickCount() == 1){
                App.selectedAcc = a;
                App.newScene("AccountDetails");
            }
        });
    }

    @FXML public void search(){
        String search = txtSearch.getText().trim();
        if(search.contains("@")){
            App.selectedAcc = AccountsDAO.findByMail(search);
        }else if(search.matches("^[a-zA-ZÁÉÍÓÚáéíúóñ]+$")){
            App.selectedAcc = AccountsDAO.findByName(search);
        }else{
            App.alert("Missclick?", "El nombre que ingresaste no es válido, recuerda: No puede tener espacios o caracteres especiales.");
            return;
        }
        if(App.selectedAcc == null){
            App.alert("Alguien ahí?", "Al parecer el usuario que ingresaste no existe.");
        }else{
            App.newScene("SearchResult");
        }
    }

    @FXML public void goBack(){
        App.newScene("LoggedAdmin");
    }

    @FXML public void signout(){
        App.newScene("Welcome");
    }
}