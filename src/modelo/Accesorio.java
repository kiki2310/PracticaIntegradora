package modelo;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Accesorio extends Producto{

	private String tipo;
	private boolean esTallaUnica;
	
	public Accesorio(String id, String descripcion, String marca, double precioCompra, double precioVenta, int stock, String tipo, boolean esTallaUnica) {
        super(id, descripcion, marca, precioCompra, precioVenta, stock);
        this.tipo = tipo;
        this.esTallaUnica = esTallaUnica;
    }
	
	@Override
    public void agregar() {
        try {
            conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            int tallaUnicaBit = this.esTallaUnica ? 1 : 0;
            
            String sql = "INSERT INTO accesorios (id, descripcion, marca, precioCompra, precioVenta, stock, tipo, esTallaUnica) " +
                         "VALUES ('" + this.id + "', '" + this.descripcion + "', '" + this.marca + "', " + 
                         this.precioCompra + ", " + this.precioVenta + ", " + this.stock + ", '" + 
                         this.tipo + "', " + tallaUnicaBit + ")";
            
            Statement stmt = con.createStatement();
            if (stmt.executeUpdate(sql) > 0) {
                JOptionPane.showMessageDialog(null, "Accesorio agregado al inventario con exito");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar: " + e.toString());
        }
    }
	
	
	@Override
    public void buscar() { 
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM accesorios WHERE id = '" + this.id + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                this.descripcion = rs.getString("descripcion");
                this.marca = rs.getString("marca");
                this.precioCompra = rs.getDouble("precioCompra");
                this.precioVenta = rs.getDouble("precioVenta");
                this.stock = rs.getInt("stock");
                this.tipo = rs.getString("tipo");
                this.esTallaUnica = rs.getBoolean("esTallaUnica"); 
                
                String mensajeTalla = this.esTallaUnica ? "Sí" : "No";
                
                JOptionPane.showMessageDialog(null, 
                    "Encontrado\n" +
                    "Descripción: " + this.descripcion + "\n" +
                    "Tipo: " + this.tipo + "\n" +
                    "¿Es talla única?: " + mensajeTalla + "\n" +
                    "Stock: " + this.stock);
            } else {
                JOptionPane.showMessageDialog(null, "No existe el id de accesorio: " + this.id);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e.toString());
        }
    }
	
	public void buscar(String descripcionBusqueda) {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM accesorios WHERE descripcion = '" + descripcionBusqueda + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                this.id = rs.getString("id");
                this.marca = rs.getString("marca");
                this.tipo = rs.getString("tipo");
                this.stock = rs.getInt("stock");
                
                JOptionPane.showMessageDialog(null, "Encontrado\nID: " + this.id + "\nTipo: " + this.tipo + "\nStock: " + this.stock);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro ningun accesorio con esa descripción.");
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
            
            int tallaUnicaBit = this.esTallaUnica ? 1 : 0;
            
            String sql = "UPDATE accesorios SET descripcion = '" + this.descripcion + "', marca = '" + this.marca + 
                         "', precioCompra = " + this.precioCompra + ", precioVenta = " + this.precioVenta + 
                         ", stock = " + this.stock + ", tipo = '" + this.tipo + 
                         "', esTallaUnica = " + tallaUnicaBit + 
                         " WHERE id = '" + this.id + "'";
            
            Statement stmt = con.createStatement();
            if (stmt.executeUpdate(sql) > 0) {
                JOptionPane.showMessageDialog(null, "Datos del accesorio actualizados");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo actualizar, verifica que el ID exista");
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
            
            String sql = "DELETE FROM accesorios WHERE id = '" + this.id + "'";
            Statement stmt = con.createStatement();
            if (stmt.executeUpdate(sql) > 0) {
                JOptionPane.showMessageDialog(null, "Accesorio eliminado");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo eliminar, el ID no existe.");
            }
            con.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.toString());
        }
    }
}
	

