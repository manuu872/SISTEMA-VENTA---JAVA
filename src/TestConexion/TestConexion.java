package TestConexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestConexion {
    public static void main(String[] args) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            Connection cn = DriverManager.getConnection(
                "jdbc:sqlserver://DESKTOP-0O015S3\\manuj:1433;databaseName=SistemaVentas;encrypt=true;trustServerCertificate=true;",
                "sa",  // Cambiá si usás otro usuario
                "admin123"  // Y poné tu contraseña real
            );
            System.out.println("✅ Conectado a SQL Server con éxito!");
            cn.close();
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("❌ Error al conectar: " + e.getMessage());
        }
    }
}
