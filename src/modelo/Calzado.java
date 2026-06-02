package modelo;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Calzado extends Producto{

	private double numeroMedida;
	private String material;
	private String tipoCalzado;
	
	public Calzado(String id, String descripcion, String marca, double precioCompra, double precioVenta, int stock, double numeroMedida, String material, String tipoCalzado) {
        super(id, descripcion, marca, precioCompra, precioVenta, stock);
        this.numeroMedida = numeroMedida;
        this.material = material;
        this.tipoCalzado = tipoCalzado;
    }
	
	@Override
    public void agregar() {
        try {
            conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "INSERT INTO calzado (id, descripcion, marca, precioCompra, precioVenta, stock, numeroMedida, material, tipoCalzado) " +
                         "VALUES ('" + this.id + "', '" + this.descripcion + "', '" + this.marca + "', " + 
                         this.precioCompra + ", " + this.precioVenta + ", " + this.stock + ", " + 
                         this.numeroMedida + ", '" + this.material + "', '" + this.tipoCalzado + "')";
            
            Statement stmt = con.createStatement();
            if (stmt.executeUpdate(sql) > 0) {
                JOptionPane.showMessageDialog(null, "Calzado agregado al inventario con exito");
            }        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar: " + e.toString());
        }
    }
	
	
	@Override
    public void buscar() { 
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM calzado WHERE id = '" + this.id + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                this.descripcion = rs.getString("descripcion");
                this.marca = rs.getString("marca");
                this.precioCompra = rs.getDouble("precioCompra");
                this.precioVenta = rs.getDouble("precioVenta");
                this.stock = rs.getInt("stock");
                this.numeroMedida = rs.getDouble("numeroMedida");
                this.material = rs.getString("material");
                this.tipoCalzado = rs.getString("tipoCalzado");
                
                JOptionPane.showMessageDialog(null, "Encontrado\nDescripcion: " + this.descripcion + "\nTalla: " + this.numeroMedida + "\nStock: " + this.stock);
            } else {
                JOptionPane.showMessageDialog(null, "No existe el id de calzado: " + this.id);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e.toString());
        }
    }

    public void buscar(String descripcionBusqueda) {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM calzado WHERE descripcion = '" + descripcionBusqueda + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                this.id = rs.getString("id");
                this.marca = rs.getString("marca");
                this.stock = rs.getInt("stock");
                this.numeroMedida = rs.getDouble("numeroMedida");
                JOptionPane.showMessageDialog(null, "Encontrado\nID: " + this.id + "\nMarca: " + this.marca + "\nTalla: " + this.numeroMedida + "\nStock: " + this.stock);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro calzado con esa descripcion");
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
            
            String sql = "UPDATE calzado SET descripcion = '" + this.descripcion + "', marca = '" + this.marca + 
                         "', precioCompra = " + this.precioCompra + ", precioVenta = " + this.precioVenta + 
                         ", stock = " + this.stock + ", numeroMedida = " + this.numeroMedida + 
                         ", material = '" + this.material + "', tipoCalzado = '" + this.tipoCalzado + 
                         "' WHERE id = '" + this.id + "'";
            
            Statement stmt = con.createStatement();
            if (stmt.executeUpdate(sql) > 0) {
                JOptionPane.showMessageDialog(null, "Datos del calzado actualizados");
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
            
            String sql = "DELETE FROM calzado WHERE id = '" + this.id + "'";
            Statement stmt = con.createStatement();
            if (stmt.executeUpdate(sql) > 0) {
                JOptionPane.showMessageDialog(null, "Calzado eliminado");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo eliminar, el ID no existe");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.toString());
        }
    }
	
	
	
}
