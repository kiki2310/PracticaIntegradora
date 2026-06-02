package modelo;

public abstract class Producto {

	protected String id;
	protected String descripcion;
	protected String marca;
	protected double precioCompra;
	protected double precioVenta;
	protected int stock;
	
	public Producto(String id, String descripcion, String marca, double precioCompra, double precioVenta, int stock) {
		this.id = id;
		this.descripcion = descripcion;
		this.marca = marca;
		this.precioCompra = precioCompra;
		this.precioVenta = precioVenta;
		this.stock = stock;	
	}
	
	public abstract void agregar();
	public abstract void buscar();
	public abstract void actualizar();
	public abstract void eliminar();
	
}
