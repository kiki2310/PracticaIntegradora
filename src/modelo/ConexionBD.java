package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ConexionBD {

    private String bd = "CrudStore";
    private String url = "jdbc:sqlserver://localhost:1433;databaseName=" + bd + ";encrypt=true;trustServerCertificate=true;";
    private String user = "sa";
    private String password = "jffp1234";
    
    private Connection con = null;

    public Connection getConexion() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver"); 
            
            con = DriverManager.getConnection(url, user, password); 
            
            JOptionPane.showMessageDialog(null, "La conexion se llevo a cabo con exito :P");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al conectarse con la bd: " + e.toString());
        } catch (ClassNotFoundException cE) {
            JOptionPane.showMessageDialog(null, "Class Not Found Exception: " + cE.toString());
        }
        
        return con;
    }
}