package com.proyecto.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.proyecto.database.DBConnect;
import com.proyecto.models.Product;

public class ProductDAO {
    
    public boolean insertProduct(Product prd){
        String query = "INSERT INTO productos(nombre, precio, cantidad) VALUES(?, ?, ?)";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, prd.getName());
            ps.setDouble(2, prd.getPrice());
            ps.setInt(3, prd.getQuantity());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al importar producto.");
            e.printStackTrace();
            return false;
        }
    }

    public List<Product> getAllProducts(){
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM productos";

        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);

            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Product prd = new Product(rs.getInt("id"), rs.getString("nombre"), rs.getDouble("precio"), rs.getInt("cantidad"));
                products.add(prd);
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar productos.");
            e.printStackTrace();
        }
        return products;
    }

    public boolean updateProduct(Product prd){
        String query = "UPDATE productos SET nombre = ?, precio = ?, cantidad = ?, id = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, prd.getName());
            ps.setDouble(2, prd.getPrice());
            ps.setInt(3, prd.getQuantity());
            ps.setInt(4, prd.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al importar producto.");
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteProduct(int id){
        String query = "DELETE FROM productos WHERE id = ?";
        try {
            Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar producto.");
            e.printStackTrace();
            return false;
        }
    }
}
