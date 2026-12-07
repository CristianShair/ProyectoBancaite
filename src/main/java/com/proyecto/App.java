package com.proyecto;

import java.security.SecureRandom;
import java.sql.Connection;

import com.proyecto.database.DBConnect;
import com.proyecto.models.Account;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {
    public static Account currentAcc;
    public static Account selectedAcc;
    private static Scene scene;
    public FXMLLoader loader = new FXMLLoader(getClass().getResource("/pages/Welcome.fxml"));
    public Parent root;

    @Override
    public void start(Stage stage) {
        try {
            Connection connection = DBConnect.connect();
            System.out.println("Si jala :3");
        } catch (Exception e){
            e.printStackTrace();
            System.err.println("No se pudo conectar.");
        }
        /*var layout = new VBox();
        layout.setSpacing(15);
        layout.setAlignment(Pos.CENTER);

        var lblName = new Label();
        lblName.setText("Nombre");
        var inputName = new TextField();

        var lblEmail = new Label();
        lblEmail.setText("Correo");
        var inputEmail = new TextField();

        var lblPhone = new Label();
        lblPhone.setText("Phone");
        var inputPhone = new TextField();

        var lblPassword = new Label();
        lblPassword.setText("Contraseña");
        var inputPassword = new TextField();

        var lblPassword2 = new Label();
        lblPassword2.setText("Contraseña");
        var inputPassword2 = new TextField();

        var btnSave = new Button("Aceptar");

        btnSave.setOnAction(e ->{
            btnSave.setDisable(true);
            var notif = new Alert(Alert.AlertType.ERROR);
            String name = inputName.getText().toLowerCase().trim();
            String validate = "^[a-z]+$";

            if (name.length() < 3 || name.length() > 25 || !name.matches(validate)){
                notif.setTitle("Nombre no válido");
                notif.setContentText("El nombre de usuario no cumple con la longitud (Menos de 25 caracteres y mayor a 3) sin espacios");
                notif.showAndWait();
                btnSave.setDisable(false);
                return;
            }

            String password = inputPassword.getText();
            String password2 = inputPassword2.getText();
        });

        layout.getChildren().addAll(lblName, inputName, lblEmail, inputEmail, lblPhone, inputPhone, lblPassword, inputPassword, lblPassword2, inputPassword2, btnSave);
        layout.setSpacing(20);*/
            
        try{
            root = loader.load();
        } catch (Exception e){
            System.out.println("File couldn't be loaded. Stack trace:");
            e.printStackTrace();
            return;
        }
        scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void newScene(String newScene){
        try{
            Parent root = FXMLLoader.load(App.class.getResource(("/pages/" + newScene + ".fxml")));
            scene.setRoot(root);
        } catch (Exception e){
            System.out.println("File couldn't be loaded. Stack trace:");
            e.printStackTrace();
        }
    }

    public static String genCode(){
        SecureRandom rand = new SecureRandom();
        String code = String.format("%04d", rand.nextInt(10000));
        return code;
    }

    public static void alert(String title, String msg){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }

}