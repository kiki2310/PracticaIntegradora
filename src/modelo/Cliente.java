package modelo;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

import javax.swing.JOptionPane;

public class Cliente extends Persona {

	private String correoElectronico;
	
	public Cliente (String nombre, String telefono, String correoElectronico) {
		super(nombre, telefono);
		this.correoElectronico = correoElectronico;
	}
	
	@Override
    public void agregar() {
        try {
            conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "INSERT INTO clientes (nombre, telefono, correoElectronico) " +
                         "VALUES ('" + this.nombre + "', '" + this.telefono + "', '" + this.correoElectronico + "')";
            
            Statement stmt = con.createStatement();
            int filasAfectadas = stmt.executeUpdate(sql);
            
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Cliente registrado con exito");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar el cliente: " + e.toString());
        }
    }
	
	@Override
    public void buscar() {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM clientes WHERE correoElectronico = '" + this.correoElectronico + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                this.nombre = rs.getString("nombre");
                this.telefono = rs.getString("telefono");
                JOptionPane.showMessageDialog(null, "Cliente Encontrado\nNombre: " + this.nombre + "\nTelefono: " + this.telefono);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro ningun cliente con el correo: " + this.correoElectronico);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e.toString());
        }
    }

    public void buscar(String nombreBusqueda) {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM clientes WHERE nombre = '" + nombreBusqueda + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                this.telefono = rs.getString("telefono");
                this.correoElectronico = rs.getString("correoElectronico");
                JOptionPane.showMessageDialog(null, "Cliente Encontrado\nCorreo: " + this.correoElectronico + "\nTelefono: " + this.telefono);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro ningun cliente llamado: " + nombreBusqueda);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e.toString());
        }
    }
    
    @Override
    public void actualizar() {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "UPDATE clientes SET " +
                         "nombre = '" + this.nombre + "', " +
                         "telefono = '" + this.telefono + "' " +
                         "WHERE correoElectronico = '" + this.correoElectronico + "'";
            
            Statement stmt = con.createStatement();
            int filasAfectadas = stmt.executeUpdate(sql);
            
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Datos del cliente actualizados con exito");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo actualizar, verifica que el correo exista");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.toString());
        }
    }
    @Override
    public void eliminar() {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "DELETE FROM clientes WHERE correoElectronico = '" + this.correoElectronico + "'";
            
            Statement stmt = con.createStatement();
            int filasAfectadas = stmt.executeUpdate(sql);
            
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Cliente eliminado correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo eliminare, el correo no existe");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.toString());
        }
    }
}
