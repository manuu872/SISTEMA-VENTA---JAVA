package Modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ProveedorDAO {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    Conexion cn = new Conexion();

    // Registrar proveedor
   public void registrarProveedor(Proveedor p) {
    String sql = "INSERT INTO Proveedores (Cuit, Nombre, Telefono, Direccion, RazonSocial) VALUES (?, ?, ?, ?, ?)";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, p.getCuit());
        ps.setString(2, p.getNombre());
        ps.setString(3, p.getTelefono());
        ps.setString(4, p.getDireccion());
        ps.setString(5, p.getRazonSocial());
        ps.executeUpdate();
        con.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al registrar proveedor: " + e.getMessage());
    }
}

    // Listar proveedores
    public List<Proveedor> listarProveedores() {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM Proveedores";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Proveedor p = new Proveedor();
                p.setId(rs.getLong("Id"));
                p.setCuit(rs.getString("Cuit"));
                p.setNombre(rs.getString("Nombre"));
                p.setTelefono(rs.getString("Telefono"));
                p.setDireccion(rs.getString("Direccion"));
                p.setRazonSocial(rs.getString("RazonSocial"));
                lista.add(p);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al listar proveedores: " + e.getMessage());
        }
        return lista;
    }

    // Editar proveedor
 public boolean modificarProveedor(Proveedor p) {
    String sql = "UPDATE Proveedores SET Cuit = ?, Nombre = ?, Telefono = ?, Direccion = ?, RazonSocial = ? WHERE Id = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, p.getCuit());
        ps.setString(2, p.getNombre());
        ps.setString(3, p.getTelefono());
        ps.setString(4, p.getDireccion());
        ps.setString(5, p.getRazonSocial());
        ps.setLong(6, p.getId()); // ⚠️ Usa el ID para ubicar el registro
        ps.executeUpdate();
        con.close();
        return true;
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al modificar proveedor: " + e.getMessage());
        return false;
    }
}




    // Eliminar proveedor
    public boolean eliminarProveedor(int id) {
    String sql = "DELETE FROM Proveedores WHERE Id = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
        return true;
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al eliminar proveedor: " + e.getMessage());
        return false;
    }
}

    public int obtenerIdPorCuit(String cuit) {
    int id = -1;
    String sql = "SELECT Id FROM Proveedores WHERE Cuit = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, cuit);
        rs = ps.executeQuery();
        if (rs.next()) {
            id = rs.getInt("Id");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al obtener ID del proveedor: " + e.getMessage());
    }
    return id;
}
     

}

