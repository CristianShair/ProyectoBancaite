package com.proyecto.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.proyecto.App;
import com.proyecto.database.DBConnect;
import com.proyecto.models.Account;

public class AccountsDAO {

    public static Account getAccount(int id){
        String query = "SELECT * FROM Cuentas WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            Account acc = new Account(rs.getInt("ID_Cuentas"), rs.getString("Nombre"), rs.getString("Apellido"), rs.getInt("Edad"), rs.getString("CorreoElectronico"), rs.getString("Contraseña"), rs.getString("Numerodetelefono"), rs.getInt("NumeroCuenta"), rs.getInt("Saldo"));
            return acc;
        } catch (Exception e) {
            System.err.println("No se pudo obtener la cuenta.");
            e.printStackTrace();
            Account acc = new Account("Not found", "Not found", 0, "Not found", "N/A", "N/A");
            return acc;
        }
    }
    
    public static boolean insertNewAccount(Account acc){
        String query = "INSERT INTO Cuentas(ID_Cuentas, Nombre, Apellido, Edad, CorreoElectronico, Contraseña, Numerodetelefono, NumeroCuenta, Saldo) VALUES(NULL, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, acc.getName());
            ps.setString(2, acc.getSurname());
            ps.setInt(3, acc.getAge());
            ps.setString(4, acc.getEmail());
            ps.setString(5, acc.getPassword());
            ps.setString(6, acc.getPNumber());
            ps.setInt(7, acc.getAccNumber());
            ps.setInt(8, 0);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            App.alert("Oops!", "No se pudo crear la cuenta.");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean removeAcc(int id){
        String query = "DELETE * FROM Cuentas WHERE id = ? AND(Saldo = 0)";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("No se pudo eliminar al usario.");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateAcc(String field, String value, int id){
        String query = "UPDATE Cuentas SET ? = ? WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, field);
            ps.setString(2, value);
            ps.setInt(3, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("No se pudo modificar el campo.");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateAcc(String field, int value, int id){
        String query = "UPDATE Cuentas SET ? = ? WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, field);
            ps.setInt(2, value);
            ps.setInt(3, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("No se pudo modificar el campo.");
            e.printStackTrace();
            return false;
        }
    }

    public static List<Account> getAllAccounts(){
        List<Account> accounts = new ArrayList<>();
        String query = "SELECT * FROM Cuentas";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Account acc = new Account(rs.getInt("ID_Cuentas"), rs.getString("Nombre"), rs.getString("Apellido"), rs.getInt("Edad"), rs.getString("CorreoElectronico"), rs.getString("Contraseña"), rs.getString("Numerodetelefono"), rs.getInt("NumeroCuenta"), rs.getInt("Saldo"));
                accounts.add(acc);
            }
            return accounts;
        } catch (SQLException e) {
            App.alert("Error", "No se pudo alcanzar el usuario o no existe.");
            e.printStackTrace();
            return accounts;
        }
    }

    public static List<Account> reachAcc(int id){
        List<Account> accounts = new ArrayList<>();
        String query = "SELECT * FROM Cuentas WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Account acc = new Account(rs.getInt("ID_Cuentas"), rs.getString("Nombre"), rs.getString("Apellido"), rs.getInt("Edad"), rs.getString("CorreoElectronico"), rs.getString("Contraseña"), rs.getString("Numerodetelefono"), rs.getInt("NumeroCuenta"), rs.getInt("Saldo"));
                accounts.add(acc);
            }
            return accounts;
        } catch (SQLException e) {
            App.alert("Error", "No se pudo alcanzar el usuario o no existe.");
            e.printStackTrace();
            return accounts;
        }
    }
}
