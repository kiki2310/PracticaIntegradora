package modelo;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

import javax.swing.JOptionPane;

public class Empleado extends Persona {

	private String usuario;
	private String contrasena;
	private String turno;
	private String puesto;
	
	public Empleado(String nombre, String telefono, String usuario, String contrasena, String turno, String puesto) {
		super(nombre,telefono);
		this.usuario = usuario;
		this.contrasena = contrasena;
		this.turno = turno;
		this.puesto = puesto;
	}
	//agregar
	@Override
	public void agregar() {
		conexionBD db = new conexionBD();
		try (Connection con = db.getConexion()){
			String sql = "INSERT INTO empleados (nombre, telefono, usuario, contrasena, turno, puesto) " +
                    "VALUES ('" + this.nombre + "', '" + this.telefono + "', '" + this.usuario + 
                    "', '" + this.contrasena + "', '" + this.turno + "', '" + this.puesto + "')";
	
	Statement stmt = con.createStatement();
	int filasAfectadas = stmt.executeUpdate(sql);
	
			if(filasAfectadas > 0) {
				JOptionPane.showMessageDialog(null, "Empleado registrado con exito");
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "Error al guardar el empleado: " + e.toString());
		}
	}

	//buscar
    @Override
    public void buscar() {
        try {
            conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM empleados WHERE usuario = '" + this.usuario + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs. next()) {
                this.nombre = rs.getString("nombre");
                this.telefono = rs.getString("telefono");
                JOptionPane.showMessageDialog(null, "Encontrado: \nNombre: " + this.nombre + "\nTelefono: " + this.telefono);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro ningun empleado con el usuario: " + this.usuario);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.toString());
        }
    }

    public void buscar(String nombreBusqueda) {
        try {
            conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM empleados WHERE nombre = '" + nombreBusqueda + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                this.telefono = rs.getString("telefono");
                this.usuario = rs.getString("usuario");
                JOptionPane.showMessageDialog(null, "¡Encontrado!\nUsuario: " + this.usuario + "\nTeléfono: " + this.telefono);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró ningún empleado llamado: " + nombreBusqueda);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.toString());
        }
    }
    
    @Override
    public void actualizar() {
        try {
            conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "UPDATE empleados SET " +
                         "nombre = '" + this.nombre + "', " +
                         "telefono = '" + this.telefono + "', " +
                         "contrasena = '" + this.contrasena + "', " +
                         "turno = '" + this.turno + "', " +
                         "puesto = '" + this.puesto + "' " +
                         "WHERE usuario = '" + this.usuario + "'";
            
            Statement stmt = con.createStatement();
            int filasAfectadas = stmt.executeUpdate(sql);
            
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Datos del empleado actualizados con exito");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo actualizar, verifica que el usuario exista");
            }
            
            con.close();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.toString());
        }
    }
    
	@Override
	public void eliminar() {
        try {
            conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "DELETE FROM empleados WHERE usuario = '" + this.usuario + "'";
            Statement stmt = con.createStatement();
            
            int filasAfectadas = stmt.executeUpdate(sql);
            
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Empleado eliminado correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo eliminar, el usuario no existe");
            }
            
            con.close();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.toString());
        }
    }
	
	public boolean autenticar() {
        boolean accesoConcedido = false; 
        
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM empleados WHERE usuario = '" + this.usuario + "' AND contrasena = '" + this.contrasena + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                accesoConcedido = true; 
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error en la base de datos al autenticar: " + e.toString());
        }
        
        return accesoConcedido; 
    }
}
