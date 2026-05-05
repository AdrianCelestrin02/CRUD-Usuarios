package modelo;

public class Usuario {
	private int id;
	private String nombre;
	private int edad;
	
	public Usuario(int id, String nombre, int edad) {
		this.id = id;
		this.nombre = nombre;
		this.edad = edad;
	}
	
	public Usuario( String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
	}
	
	

	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}

	/**
	 * @return the nombre
	 */
	public String getNombre() {
		return nombre;
	}

	/**
	 * @return the edad
	 */
	public int getEdad() {
		return edad;
	}

}
