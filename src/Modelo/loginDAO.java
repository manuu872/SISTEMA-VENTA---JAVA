package Modelo;
import java.sql.*;
import Modelo.login;


public class loginDAO {
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    Conexion cn = new Conexion();

    public loginDAO() {
  
    }

   public login loginn(String correo, String contraseña) {
    login l = new login();
    String sql = "SELECT * FROM Usuarios WHERE Correo = ? AND Contraseña = ?";

    try {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
      Connection cn = DriverManager.getConnection(
    "jdbc:sqlserver://localhost:1433;databaseName=SistemaVentas;encrypt=true;trustServerCertificate=true;",
    "sa",
    "admin123"
);

        PreparedStatement ps = cn.prepareStatement(sql);
        ps.setString(1, correo);
        ps.setString(2, contraseña);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            l.setId(rs.getInt("Id"));
            l.setNombre(rs.getString("Nombre"));
            l.setCorreo(rs.getString("Correo"));
            l.setPass(rs.getString("Contraseña"));
            l.setRol(rs.getString("rol"));
            
        }

        cn.close();

    } catch (Exception e) {
        System.out.println("Error al iniciar sesión: " + e.getMessage());
    }

    return l;
}
   public boolean Registrar(login reg) {
    String sql = "INSERT INTO usuarios (nombre, correo, pass, rol) VALUES (?,?,?,?)";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, reg.getNombre());
        ps.setString(2, reg.getCorreo());
        ps.setString(3, reg.getPass());
        ps.setString(4, reg.getRol());
        ps.execute();
        return true;
    } catch (SQLException e) {
        System.out.println(e.toString());
        return false;
    }
}
public boolean cambiarContraseña(String correo, String nuevaPass) {
    String sql = "UPDATE Usuarios SET Contraseña = ? WHERE Correo = ?";
    try {
        con = cn.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, nuevaPass);
        ps.setString(2, correo);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.out.println("Error al cambiar contraseña: " + e.toString());
        return false;
    }
}



}
