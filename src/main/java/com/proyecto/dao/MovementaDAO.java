package com.proyecto.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.proyecto.App;
import com.proyecto.database.DBConnect;
import com.proyecto.models.Movement;

public class MovementaDAO {

    public static boolean newDeposit(int id, int ammount){
        String query = "INSERT INTO Movimientos(ID_Movimiento, ID_Cuentas, Concepto, Monto, FechaMovimiento) VALUES(NULL, ?, ?, ?, NOW())";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, "Depósito.");
            ps.setInt(3, ammount);
            AccountsDAO.updateAcc("Saldo", ("Saldo + " + ammount), id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            App.alert("Oops!", "No se pudo realizar el movimiento");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean newWithdraw(int id, int ammount){
        String query = "INSERT INTO Movimientos(ID_Movimiento, ID_Cuentas, Concepto, Monto, FechaMovimiento) VALUES(NULL, ?, ?, ?, NOW())";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, "Retiro");
            ps.setInt(3, ammount);
            AccountsDAO.updateAcc("Saldo", ("Saldo - " + ammount), id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            App.alert("Oops!", "No se pudo realizar el movimiento");
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean newTransfer(int SenderID, int RecieverID, int ammount){
        String query = "INSERT INTO Transferencias(ID_Transferencia, ID_Remitente, ID_Destinatario, Monto, FechaMovimiento) VALUES(NULL, ?, ?, ?, ?)";
        try{
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, SenderID);
            ps.setInt(2, RecieverID);
            ps.setInt(3, ammount);
            ps.setString(4, "NULL()");
            AccountsDAO.updateAcc("Saldo", ("Saldo - " + ammount), SenderID);
            AccountsDAO.updateAcc("Saldo", ("Saldo + " + ammount), RecieverID);
            return ps.executeUpdate() > 0;
        }catch(SQLException e){
            App.alert("Oops!", "No se pudo realizar la transferencia.");
            e.printStackTrace();
            return false;
        }
    }

    public static List<Movement> getMovements(int id){
        List<Movement> movements = new ArrayList<>();
        String query = "SELECT Movimientos.Monto AS Monto, Movimientos.Concepto AS Concepto, Movimientos.FechaMovimiento FROM Movimientos WHERE ID_Cuentas = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Movement mvn = new Movement(rs.getInt("Monto"), rs.getString("Concepto"), rs.getString("FechaMovimiento"));
                movements.add(mvn);
            }
            return movements;
        } catch (SQLException e) {
            System.err.println("No se pudo extraer la lista.");
            e.printStackTrace();
            return movements;
        }
    }

    public static List<Movement> getTransfers(int id){
        List<Movement> movements = new ArrayList<>();
        String query = "SELECT Cuentas.NumeroCuenta AS Destinatario, Transferencias.Monto AS Monto, Transferencias.FechaMovimiento AS Fecha FROM Transferencias INNER JOIN Cuentas ON Transferencias.ID_Destirnatario = Cuentas.ID_Cuentas WHERE ID_Remitente = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Movement mvn = new Movement(rs.getInt("Destinatario"), rs.getInt("Monto"), rs.getString("Fecha"));
                movements.add(mvn);
            }
            return movements;
        } catch (SQLException e) {
            System.err.println("No se pudo obtener la lista.");
            e.printStackTrace();
            return movements;
        }
    }
}
