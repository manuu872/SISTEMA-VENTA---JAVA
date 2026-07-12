package Modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ProductoDAO {
    Conexion cn = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public boolean registrarProducto(Producto p) {
        String sql = "INSERT INTO Productos2 (Codigo, Descripcion, Stock, Precio) VALUES (?, ?, ?, ?)";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getDescripcion());
            ps.setInt(3, p.getStock());
            ps.setDouble(4, p.getPrecio());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al registrar producto: " + e.getMessage());
            return false;
        }
    }

    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM Productos2";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Producto p = new Producto();
                p.setCodigo(rs.getString("Codigo"));
                p.setDescripcion(rs.getString("Descripcion"));
                p.setStock(rs.getInt("Stock"));
                p.setPrecio(rs.getDouble("Precio"));
                lista.add(p);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al listar productos: " + e.getMessage());
        }
        return lista;
    }

    public boolean eliminarProducto(String codigo) {
        String sql = "DELETE FROM Productos2 WHERE Codigo = ?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }
    public Producto buscarProductoPorCodigo(String codigo) {
    Producto p = null;
    String sql = "SELECT * FROM Productos2 WHERE Codigo = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, codigo);
        rs = ps.executeQuery();
        if (rs.next()) {
            p = new Producto();
            p.setCodigo(rs.getString("Codigo"));
            p.setDescripcion(rs.getString("Descripcion"));
            p.setPrecio(rs.getDouble("Precio"));
            p.setStock(rs.getInt("Stock"));
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al buscar producto: " + e.getMessage());
    }
    return p;
}
    public boolean actualizarStock(int nuevoStock, String codigo) {
    String sql = "UPDATE Productos2 SET Stock = ? WHERE Codigo = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setInt(1, nuevoStock);
        ps.setString(2, codigo);
        return ps.executeUpdate() > 0;
    } catch (Exception e) {
        System.out.println("Error al actualizar stock: " + e.toString());
        return false;
    }
}
    public boolean modificarProducto(Producto prod) {
    String sql = "UPDATE Productos2 SET Descripcion = ?, Stock = ?, Precio = ? WHERE Id = ?";
    
    try {
        Connection con = cn.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, prod.getDescripcion());
        ps.setInt(2, prod.getStock());
        ps.setDouble(3, prod.getPrecio());
        ps.setString(4, prod.getCodigo());
        ps.executeUpdate();
        return true;
    } catch (SQLException e) {
        System.out.println("Error al modificar producto: " + e.toString());
        return false;
    }
}

   

}
