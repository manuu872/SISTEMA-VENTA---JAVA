package Modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import Modelo.Conexion;
import Modelo.Cliente;

public class ClienteDAO {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    Conexion cn = new Conexion();

    // GUARDAR CLIENTE
    public void registrarCliente(Cliente c) {
    String sql = "INSERT INTO Clientes (Dni, Nombre, Telefono, Direccion, Razon) VALUES (?, ?, ?, ?, ?)";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, c.getDni());
        ps.setString(2, c.getNombre());
        ps.setString(3, c.getTelefono());
        ps.setString(4, c.getDireccion());
        ps.setString(5, c.getRazon());
        ps.executeUpdate();
        con.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "❌ Error al guardar cliente: " + e.getMessage());
    }
}

     public Cliente buscarClientePorDni(String dni) {
    Cliente cliente = null;
    String sql = "SELECT * FROM Clientes WHERE Dni = ?";

    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, dni);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            cliente = new Cliente();
            cliente.setId(rs.getInt("Id"));
            cliente.setNombre(rs.getString("Nombre"));
            // Podés traer más campos si querés
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al buscar cliente: " + e.getMessage());
    }

    return cliente;
}

    // LISTAR CLIENTES
    public List<Cliente> listarClientes() {
    List<Cliente> lista = new ArrayList<>();
    String sql = "SELECT * FROM Clientes";
    
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        rs = ps.executeQuery();

        while (rs.next()) {
            Cliente c = new Cliente();
            c.setId(rs.getInt("Id"));
            c.setDni(rs.getString("Dni"));
            c.setNombre(rs.getString("Nombre"));
            c.setTelefono(rs.getString("Telefono"));
            c.setDireccion(rs.getString("Direccion"));
            c.setRazon(rs.getString("Razon"));
            lista.add(c);
        }

        con.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "❌ Error al listar clientes: " + e.getMessage());
    }

    return lista;
}


    // MODIFICAR CLIENTE
  public boolean modificarCliente(Cliente c) {
    String sql = "UPDATE Clientes SET Dni=?, Nombre=?, Telefono=?, Direccion=?, Razon=? WHERE Id=?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, c.getDni());
        ps.setString(2, c.getNombre());
        ps.setString(3, c.getTelefono());
        ps.setString(4, c.getDireccion());
        ps.setString(5, c.getRazon());
        ps.setInt(6, c.getId()); // Este ID es el que indica qué fila modificar
        ps.executeUpdate();
        con.close();
        return true;
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "❌ Error al modificar cliente: " + e.getMessage());
        return false;
    }
}





    // ELIMINAR CLIENTE
  public boolean eliminarCliente(int id) {
    String sql = "DELETE FROM Clientes WHERE Id=?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
        return true;
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "❌ Error al eliminar cliente: " + e.getMessage());
        return false;
    }
}




}

