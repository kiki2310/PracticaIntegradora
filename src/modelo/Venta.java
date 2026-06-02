package modelo;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Venta {
    
    private String folio;
    private String fecha;
    private double subtotal;
    private double total;

    public Venta(String folio, String fecha, double subtotal, double total) {
        this.folio = folio;
        this.fecha = fecha;
        this.subtotal = subtotal;
        this.total = total;
    }


    public void agregar() {
        try {
            conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "INSERT INTO ventas (folio, fecha, subtotal, total) " +
                         "VALUES ('" + this.folio + "', '" + this.fecha + "', " + 
                         this.subtotal + ", " + this.total + ")";
            
            Statement stmt = con.createStatement();
            if (stmt.executeUpdate(sql) > 0) {
                System.out.println("Venta guardada en la base de datos.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar la venta: " + e.toString());
        }
    }


    public void buscar() {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "SELECT * FROM ventas WHERE folio = '" + this.folio + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                this.fecha = rs.getString("fecha");
                this.subtotal = rs.getDouble("subtotal");
                this.total = rs.getDouble("total");
                
                JOptionPane.showMessageDialog(null, 
                    "¡Ticket Encontrado!\n" +
                    "Folio: " + this.folio + "\n" +
                    "Fecha: " + this.fecha + "\n" +
                    "Total: $" + this.total);
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro ninguna venta con el folio: " + this.folio);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar la venta: " + e.toString());
        }
    }


    public void actualizar() {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "UPDATE ventas SET fecha = '" + this.fecha + "', subtotal = " + this.subtotal + 
                         ", total = " + this.total + " WHERE folio = '" + this.folio + "'";
            
            Statement stmt = con.createStatement();
            if (stmt.executeUpdate(sql) > 0) {
                JOptionPane.showMessageDialog(null, "Datos de la venta actualizados");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo actualizar, verifica que el folio exista.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar la venta: " + e.toString());
        }
    }


    public void eliminar() {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "DELETE FROM ventas WHERE folio = '" + this.folio + "'";
            Statement stmt = con.createStatement();
            if (stmt.executeUpdate(sql) > 0) {
                JOptionPane.showMessageDialog(null, "Venta eliminada ");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo eliminar, el folio no existe.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar la venta: " + e.toString());
        }
    }


    public void procesar() {
        this.agregar();
        JOptionPane.showMessageDialog(null, "Compra procesada con éxito\nFolio: " + this.folio + "\nTotal a pagar: $" + this.total);
    }

    public void descontar(String tablaProducto, String idProducto, int cantidadComprada) {
        try {
        	conexionBD db = new conexionBD();
            Connection con = db.getConexion();
            
            String sql = "UPDATE " + tablaProducto + " SET stock = stock - " + cantidadComprada + 
                         " WHERE id = '" + idProducto + "'";
            
            Statement stmt = con.createStatement();
            int descuentoAplicado = stmt.executeUpdate(sql);
            
            if (descuentoAplicado == 0) {
                JOptionPane.showMessageDialog(null, "Advertencia: No se pudo descontar el stock, verifica el ID del producto");
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al descontar el inventario: " + e.toString());
        }
    }
}