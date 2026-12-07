package com.proyecto.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.proyecto.App;
import com.proyecto.ErrHandler;
import com.proyecto.database.DBConnect;
import com.proyecto.models.Account;
import com.proyecto.models.Movement;

public class MovementaDAO {

    public static boolean newDeposit(int id, int newAmmount, int ammount){
        String query = "UPDATE Cuentas SET Saldo = ? WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, newAmmount);
            ps.setInt(2, id);
            ps.executeUpdate();
            query = "INSERT INTO Movimientos(ID_Movimiento, ID_Cuentas, Concepto, Monto, FechaMovimiento) VALUES(NULL, ?, ?, ?, NOW())";
            ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, "Depósito");
            ps.setInt(3, ammount);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            App.alert("Oops!", "No se pudo realizar el movimiento");
            ErrHandler.filter(e);
            return false;
        }
    }

    public static boolean newWithdraw(int id, int  newAmmount, int ammount){
        try {
            String query = "UPDATE Cuentas SET Saldo = ? WHERE ID_Cuentas = ?";
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, newAmmount);
            ps.setInt(2, id);
            ps.executeUpdate();
            query = "INSERT INTO Movimientos(ID_Movimiento, ID_Cuentas, Concepto, Monto, FechaMovimiento) VALUES(NULL, ?, ?, ?, NOW())";
            ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, "Retiro");
            ps.setInt(3, ammount);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            App.alert("Oops!", "No se pudo realizar el movimiento");
            ErrHandler.filter(e);
            return false;
        }
    }
    
    public static boolean newTransfer(String recieverAccNumber, int ammount){
        int recieverID = 0;
        Account acc = null;
        Account acc2 = null;
        String query = "SELECT * FROM Cuentas WHERE NumeroCuenta = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, recieverAccNumber);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                acc = new Account(rs.getInt("ID_Cuentas"), rs.getString("Nombre"), rs.getString("Apellido"), rs.getInt("Edad"), rs.getString("CorreoElectronico"), rs.getString("Contraseña"));
            }
            if(acc != null){
                recieverID = acc.getId();
            }else{
                throw new IllegalArgumentException("Parece que esta cuenta no existe");
            }
            App.selectedAcc.reset(acc);
        } catch (SQLException e) {
            ErrHandler.filter(e);
        } catch(Exception e){
            App.alert("Oops!", e.getMessage());
        }
        query = "INSERT INTO Transferencias(ID_Transferencia, Cuenta_Origen, Cuenta_Destino, Monto, FechaMovimiento) VALUES(NULL, ?, ?, ?, NOW())";
        if(App.selectedAcc != null){
            try{
                Connection conn = DBConnect.connect();
                PreparedStatement ps = conn.prepareStatement(query);
                ps.setInt(1, App.currentAcc.getId());
                ps.setInt(2, App.selectedAcc.getId());
                ps.setInt(3, ammount);
                ps.executeUpdate();
                query = "UPDATE Cuentas SET Saldo = ? WHERE ID_Cuentas = ?";
                ps = conn.prepareStatement(query);
                ps.setInt(1, (App.selectedAcc.getBalance() + ammount));
                ps.setInt(2, App.selectedAcc.getId());
                ps.executeUpdate();
                query = "UPDATE Cuentas SET Saldo = ? WHERE ID_Cuentas = ?";
                ps = conn.prepareStatement(query);
                ps.setInt(1, (App.currentAcc.getBalance() - ammount));
                ps.setInt(2, App.currentAcc.getId());
                App.currentAcc.setBalance(App.currentAcc.getBalance() - ammount);
                return ps.executeUpdate() > 0;
            }catch(SQLException e){
                App.alert("Oops!", "No se pudo realizar la transferencia.");
                ErrHandler.filter(e);
                return false;
            }
        }else{
            return false;
        }
    }

    public static List<Movement> getMovements(int id){
        List<Movement> movements = new ArrayList<>();
        String query = "SELECT Movimientos.Monto AS Monto, Movimientos.Concepto AS Concepto, Movimientos.FechaMovimiento AS Fecha FROM Movimientos WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Movement mvn = new Movement(rs.getInt("Monto"), rs.getString("Concepto"), rs.getString("Fecha"));
                movements.add(mvn);
            }
            return movements;
        } catch (SQLException e) {
            System.err.println("No se pudo extraer la lista.");
            ErrHandler.filter(e);
            return movements;
        }
    }

    public static List<Movement> getTransfers(int id){
        List<Movement> movements = new ArrayList<>();
        String query = "SELECT Cuentas.NumeroCuenta AS Destinatario, Transferencias.Monto AS Monto, Transferencias.FechaMovimiento AS Fecha FROM Transferencias INNER JOIN Cuentas ON Transferencias.Cuenta_Destino = Cuentas.ID_Cuentas WHERE Cuenta_Destino = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Movement mvn = new Movement(rs.getString("Destinatario"), rs.getInt("Monto"), rs.getString("Fecha"));
                movements.add(mvn);
            }
            query = "SELECT Cuentas.NumeroCuenta AS Destinatario, Transferencias.Monto AS Monto, Transferencias.FechaMovimiento AS Fecha FROM Transferencias INNER JOIN Cuentas ON Transferencias.Cuenta_Origen = Cuentas.ID_Cuentas WHERE Cuenta_Origen = ?";
            ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            while(rs.next()){
                Movement mvn = new Movement(rs.getString("Destinatario"), rs.getInt("Monto"), rs.getString("Fecha"));
                movements.add(mvn);
            }
            return movements;
        } catch (SQLException e) {
            System.err.println("No se pudo obtener la lista.");
            ErrHandler.filter(e);
            return movements;
        }
    }
}
