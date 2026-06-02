package modelo;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Ropa extends Producto{

	private String talla;
	private String tipoTela;
	private String tipoRopa;
	
	public Ropa(String id, String descripcion, String marca, double precioCompra, double precioVenta, int stock, String talla, String tipoTela, String tipoRopa) {
        super(id, descripcion, marca, precioCompra, precioVenta, stock);
        this.talla = talla;
        this.tipoTela = tipoTela;
        this.tipoRopa = tipoRopa;
    }
	
	@Override
    public void agregar() {
        try {
            conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "INSERT INTO ropa (id, descripcion, marca, precioCompra, precioVenta, stock, talla, tipoTela, tipoRopa) " +
                         "VALUES ('" + this.id + "', '" + this.descripcion + "', '" + this.marca + "', " + 
                         this.precioCompra + ", " + this.precioVenta + ", " + this.stock + ", '" + 
                         this.talla + "', '" + this.tipoTela + "', '" + this.tipoRopa + "')";
            
            Statement stmt = con.createStatement();
            if (stmt.executeUpdate(sql) > 0) {
                JOptionPane.showMessageDialog(null, "Prenda de ropa agregada con exito");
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
            
            String sql = "SELECT * FROM ropa WHERE id = '" + this.id + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                this.descripcion = rs.getString("descripcion");
                this.marca = rs.getString("marca");
                this.precioCompra = rs.getDouble("precioCompra");
                this.precioVenta = rs.getDouble("precioVenta");
                this.stock = rs.getInt("stock");
                this.talla = rs.getString("talla");
                this.tipoTela = rs.getString("tipoTela");
                this.tipoRopa = rs.getString("tipoRopa");
                
                JOptionPane.showMessageDialog(null, "Encontrado\nDescripción: " + this.descripcion + "\nStock: " + this.stock);
            } else {
                JOptionPane.showMessageDialog(null, "No existe el id: " + this.id);
            }
            con.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e.toString());
        }
    }

    public void buscar(String descripcionBusqueda) {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM ropa WHERE descripcion = '" + descripcionBusqueda + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
            	this.descripcion = rs.getString("descripcion");
                this.marca = rs.getString("marca");
                this.precioCompra = rs.getDouble("precioCompra");
                this.precioVenta = rs.getDouble("precioVenta");
                this.stock = rs.getInt("stock");
                this.talla = rs.getString("talla");
                this.tipoTela = rs.getString("tipoTela");
                this.tipoRopa = rs.getString("tipoRopa");
                JOptionPane.showMessageDialog(null, "Encontrado\nID: " + this.id + "\nMarca: " + this.marca + "\nStock: " + this.stock);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro ropa con esa descripcion.");
            }
            con.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e.toString());
        }
    }
	
    @Override
    public void actualizar() {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "UPDATE ropa SET descripcion = '" + this.descripcion + "', marca = '" + this.marca + 
                         "', precioCompra = " + this.precioCompra + ", precioVenta = " + this.precioVenta + 
                         ", stock = " + this.stock + ", talla = '" + this.talla + "', tipoTela = '" + this.tipoTela + 
                         "', tipoRopa = '" + this.tipoRopa + "' WHERE id = '" + this.id + "'";
            
            Statement stmt = con.createStatement();
            if (stmt.executeUpdate(sql) > 0) {
                JOptionPane.showMessageDialog(null, "Prenda actualizada");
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
            
            String sql = "DELETE FROM ropa WHERE id = '" + this.id + "'";
            Statement stmt = con.createStatement();
            if (stmt.executeUpdate(sql) > 0) {
                JOptionPane.showMessageDialog(null, "Prenda eliminada");
            }
            con.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.toString());
        }
    }
	
}
