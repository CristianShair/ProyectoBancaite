package com.proyecto.controllers;

import com.proyecto.App;
import com.proyecto.dao.AccountsDAO;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class UpdateFieldController{
    @FXML private TextField newValue;
    String value;
    String txtCheck = "^[a-zA-ZñÑáÁéÉíÍóÓúÚ]+$";
    String numCheck = "^[0-9]+$";

    @FXML public void updateName(){
        value = newValue.getText();
        if(value.matches(txtCheck)){
            if(AccountsDAO.updateName(value, App.selectedAcc.getId())) App.alert("Exito", "Se actualizo el dato correctamente");
            App.newScene("AccountDetails");
        }else{
            App.alert("Que", "El nombre que ingresaste no es válido");
        }
    }

    @FXML public void updateSurname(){
        value = newValue.getText();
        if(value.matches(txtCheck)){
            if(AccountsDAO.updateSurname(value, App.selectedAcc.getId())) App.alert("Exito", "Se actualizo el dato correctamente");
            App.newScene("AccountDetails");
        }else{
            App.alert("Que", "El apellido que ingresaste no es válido");
        }
    }

    @FXML public void updateEmail(){
        value = newValue.getText();
        if(value.contains("@") && value.contains(".com")){
            if(AccountsDAO.updateEmail(value, App.selectedAcc.getId())) App.alert("Exito", "Se actualizo el dato correctamente");
            App.newScene("AccountDetails");
        }else{
            App.alert("Nom", "El correo que ingresaste no es válido");
        }
    }

    @FXML public void updatePhoneNumber(){
        value = newValue.getText();
        if(value.matches(numCheck)){
            if(AccountsDAO.updatePhoneNumber(value, App.selectedAcc.getId())) App.alert("Exito", "Se actualizo el dato correctamente");
            App.newScene("AccountDetails");
        }else{
            App.alert("Hola? Si?", "El numero de telefono que ingresaste no es válido");
        }
    }

    @FXML public void updatePassword(){
        value = newValue.getText();
        if(AccountsDAO.updatePassword(value, App.selectedAcc.getId())) App.alert("Exito", "Se actualizo el dato correctamente");
        App.newScene("AccountDetails");
    }

    @FXML public void updateAge(){
        value = newValue.getText();
        if(value.matches(numCheck) && Integer.parseInt(value) < 100 && Integer.parseInt(value) > 0){
            if(AccountsDAO.updateAge(Integer.parseInt(value), App.selectedAcc.getId())) App.alert("Exito", "Se actualizo el dato correctamente");
            App.newScene("AccountDetails");
        }else{
            App.alert("¿Cuantos?", "El campo de edad tiene que ser un valor numérico menor a 100.");
        }
    }

    @FXML public void updateBalance(){
        value = newValue.getText();
        if(value.matches(numCheck) && Integer.parseInt(value) > 0){
            if(AccountsDAO.updateBalance(Integer.parseInt(value), App.selectedAcc.getId())) App.alert("Exito", "Se actualizo el dato correctamente");
            App.newScene("AccountDetails");
        }else{
            App.alert("¿Cuantos?", "El nuevo saldo tiene que ser un valor numérico mayor a 0.");
        }
    }

    @FXML public void goBack(){
        App.newScene("AccountDetails");
    }
}