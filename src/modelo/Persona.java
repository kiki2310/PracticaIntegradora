package modelo;

public abstract class Persona {
	protected String nombre;	
	protected String telefono;
	
	
	public Persona (String nombre, String telefono) {
		this.nombre = nombre;
		this.telefono = telefono;
	}
	
	public abstract void agregar();
	public abstract void buscar();
	public abstract void actualizar();
	public abstract void eliminar();
	
}
