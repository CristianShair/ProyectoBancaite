package com.proyecto.controllers;

import java.util.List;

import com.proyecto.App;
import com.proyecto.dao.MovementaDAO;
import com.proyecto.models.Account;
import com.proyecto.models.Movement;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class LoggedSController{
    @FXML private Label welcomeText;
    @FXML private Label accNumber;
    @FXML private Label balanceDisplay;
    @FXML private TableView<Movement> tblMovements;
    @FXML private TableView<Movement> tblTransfers;
    @FXML private TableColumn<Movement, String> colConcept;
    @FXML private TableColumn<Movement, String> colDate;
    @FXML private TableColumn<Movement, String> colTransferDate;
    @FXML private TableColumn<Movement, String> colTargetAcc;
    @FXML private TableColumn<Movement, Integer> colAmmount;
    @FXML private TableColumn<Movement, Integer> colTransferAmmount;
    Account acc = App.currentAcc;

    @FXML public void initialize(){
        welcomeText.setText("Hola! " + acc.getName() + ".");
        accNumber.setText("Tu numero de cuenta es: " + acc.getAccNumber());
        balanceDisplay.setText(String.valueOf(acc.getBalance()));
        List<Movement> mvn = MovementaDAO.getMovements(acc.getId());
        colConcept.setCellValueFactory(new PropertyValueFactory<>("concept"));
        colAmmount.setCellValueFactory(new PropertyValueFactory<>("ammount"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        tblMovements.setItems(FXCollections.observableArrayList(mvn));
        List<Movement> trnf = MovementaDAO.getTransfers(acc.getId());
        colTargetAcc.setCellValueFactory(new PropertyValueFactory<>("accNumber"));
        colTransferDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colTransferAmmount.setCellValueFactory(new PropertyValueFactory<>("ammount"));
        tblTransfers.setItems(FXCollections.observableArrayList(trnf));
    }

    @FXML public void transferScreen(){
        App.newScene("Transfer");
    }

    @FXML public void movementsScreen(){
        App.newScene("Movement");
    }

    @FXML public void signout(){
        App.newScene("Welcome");
    }
}