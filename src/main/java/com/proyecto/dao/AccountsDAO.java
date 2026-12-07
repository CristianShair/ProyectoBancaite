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
            Account acc = new Account(rs.getInt("ID_Cuentas"), rs.getString("Nombre"), rs.getString("Apellido"), rs.getInt("Edad"), rs.getString("CorreoElectronico"), rs.getString("Contraseña"), rs.getString("Numerodetelefono"), rs.getString("NumeroCuenta"), rs.getInt("Saldo"));
            return acc;
        } catch (Exception e) {
            System.err.println("No se pudo obtener la cuenta.");
            e.printStackTrace();
            Account acc = new Account("Not found", "Not found", 0, "Not found", "N/A", "N/A");
            return acc;
        }
    }

    public static Account findByMail(String email){
        String query = "SELECT * FROM Cuentas WHERE CorreoElectronico = ?";
        Account acc = null;
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                acc = new Account(rs.getInt("ID_Cuentas"), rs.getString("Nombre"), rs.getString("Apellido"), rs.getInt("Edad"), rs.getString("CorreoElectronico"), rs.getString("Contraseña"), rs.getString("Numerodetelefono"), rs.getString("NumeroCuenta"), rs.getInt("Saldo"));
            }
            return acc;
        } catch (Exception e) {
            System.err.println("No se pudo obtener la cuenta.");
            e.printStackTrace();
            acc = null;
            return acc;
        }
    }

    public static Account findByName(String name){
        String query = "SELECT * FROM Cuentas WHERE Nombre = ?";
        Account acc = null;
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                acc = new Account(rs.getInt("ID_Cuentas"), rs.getString("Nombre"), rs.getString("Apellido"), rs.getInt("Edad"), rs.getString("CorreoElectronico"), rs.getString("Contraseña"), rs.getString("Numerodetelefono"), rs.getString("NumeroCuenta"), rs.getInt("Saldo"));
            }
            return acc;
        } catch (Exception e) {
            System.err.println("No se pudo obtener la cuenta.");
            e.printStackTrace();
            acc = null;
            return acc;
        }
    }

    public static Account findByAccNumber(String accNumber){
        String query = "SELECT * FROM Cuentas WHERE NumeroCuenta = ?";
        Account acc = null;
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, accNumber);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                acc = new Account(rs.getInt("ID_Cuentas"), rs.getString("Nombre"), rs.getString("Apellido"), rs.getInt("Edad"), rs.getString("CorreoElectronico"), rs.getString("Contraseña"), rs.getString("Numerodetelefono"), rs.getString("NumeroCuenta"), rs.getInt("Saldo"));
            }
            return acc;
        } catch (Exception e) {
            System.err.println("No se pudo obtener la cuenta.");
            e.printStackTrace();
            acc = null;
            return acc;
        }
    }

    public static Account getAdmin(String email){
        String query = "SELECT * FROM Administradores WHERE CorreoElectronico = ?";
        Account acc = null;
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                acc = new Account(
                rs.getInt("ID_Administradores"),
                rs.getString("Nombre"),
                rs.getString("Apellido"),
                rs.getInt("Edad"),
                rs.getString("CorreoElectronico"),
                rs.getString("Contraseña")
                );
            }
            return acc;
        } catch (Exception e) {
            System.err.println("No se pudo obtener la cuenta.");
            e.printStackTrace();
            acc = null;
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
            ps.setString(7, acc.getAccNumber());
            ps.setInt(8, 0);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            App.alert("Oops!", "No se pudo crear la cuenta.");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean purgeAcc(int id){
        try {
            String query = "DELETE FROM Cuentas WHERE ID_Cuentas = ?";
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

    public static boolean updateName(String newName, int id){
        String query = "UPDATE Cuentas SET Nombre = ? WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, newName);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("No se pudo modificar el campo.");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateSurname(String newSurname, int id){
        String query = "UPDATE Cuentas SET Apellido = ? WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, newSurname);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("No se pudo modificar el campo.");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateEmail(String newEmail, int id){
        String query = "UPDATE Cuentas SET CorreoElectrónico = ? WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, newEmail);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("No se pudo modificar el campo.");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updatePassword(String newPassword, int id){
        String query = "UPDATE Cuentas SET Contraseña = ? WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, newPassword);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("No se pudo modificar el campo.");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updatePhoneNumber(String newNumber, int id){
        String query = "UPDATE Cuentas SET Numerodetelefono = ? WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, newNumber);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("No se pudo modificar el campo.");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateBalance(int newBalance, int id){
        String query = "UPDATE Cuentas SET Saldo = ? WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, newBalance);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("No se pudo modificar el campo.");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateAge(int newAge, int id){
        String query = "UPDATE Cuentas SET Edad = ? WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, newAge);
            ps.setInt(2, id);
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
                Account acc = new Account(rs.getInt("ID_Cuentas"), rs.getString("Nombre"), rs.getString("Apellido"), rs.getInt("Edad"), rs.getString("CorreoElectronico"), rs.getString("Contraseña"), rs.getString("Numerodetelefono"), rs.getString("NumeroCuenta"), rs.getInt("Saldo"));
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
                Account acc = new Account(rs.getInt("ID_Cuentas"), rs.getString("Nombre"), rs.getString("Apellido"), rs.getInt("Edad"), rs.getString("CorreoElectronico"), rs.getString("Contraseña"), rs.getString("Numerodetelefono"), rs.getString("NumeroCuenta"), rs.getInt("Saldo"));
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
