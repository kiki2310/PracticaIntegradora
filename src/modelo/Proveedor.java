package modelo;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Proveedor extends Persona {

	private String empresa;
	private String rfc;
	private String direccion;
	
	public Proveedor(String nombre, String telefono, String empresa, String rfc, String direccion) {
		super(nombre,telefono);
		this.empresa = empresa;
		this.rfc = rfc;
		this.direccion = direccion;
	}
	
	@Override
    public void agregar() {
        try {
            conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "INSERT INTO proveedores (nombre, telefono, empresa, rfc, direccion) " +
                         "VALUES ('" + this.nombre + "', '" + this.telefono + "', '" + this.empresa + 
                         "', '" + this.rfc + "', '" + this.direccion + "')";
            
            Statement stmt = con.createStatement();
            int filasAfectadas = stmt.executeUpdate(sql);
            
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Proveedor registrado con exito");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar el proveedor: " + e.toString());
        }
    }
	@Override
    public void buscar() {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM proveedores WHERE rfc = '" + this.rfc + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                this.nombre = rs.getString("nombre");
                this.telefono = rs.getString("telefono");
                this.empresa = rs.getString("empresa");
                this.direccion = rs.getString("direccion");
                
                JOptionPane.showMessageDialog(null, 
                    "Proveedor Encontrado\n" +
                    "Nombre: " + this.nombre + "\n" +
                    "Empresa: " + this.empresa + "\n" +
                    "Teléfono: " + this.telefono);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro ningun proveedor con el RFC: " + this.rfc);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e.toString());
        }
    }


    public void buscar(String nombreBusqueda) {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM proveedores WHERE nombre = '" + nombreBusqueda + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                this.telefono = rs.getString("telefono");
                this.empresa = rs.getString("empresa");
                this.rfc = rs.getString("rfc");
                
                JOptionPane.showMessageDialog(null, 
                    "Proveedor Encontrado\n" +
                    "Empresa: " + this.empresa + "\n" +
                    "RFC: " + this.rfc + "\n" +
                    "Teléfono: " + this.telefono);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro ningun proveedor llamado: " + nombreBusqueda);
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
            
            String sql = "UPDATE proveedores SET " +
                         "nombre = '" + this.nombre + "', " +
                         "telefono = '" + this.telefono + "', " +
                         "empresa = '" + this.empresa + "', " +
                         "direccion = '" + this.direccion + "' " +
                         "WHERE rfc = '" + this.rfc + "'";
            
            Statement stmt = con.createStatement();
            int filasAfectadas = stmt.executeUpdate(sql);
            
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Datos del proveedor actualizados con exito");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo actualizar, verifica que el RFC sea correcto");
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
            
            String sql = "DELETE FROM proveedores WHERE rfc = '" + this.rfc + "'";
            
            Statement stmt = con.createStatement();
            int filasAfectadas = stmt.executeUpdate(sql);
            
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Proveedor eliminado correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo eliminar, el RFC no existe");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.toString());
        }
    }
}

