package appInventario;

public abstract class Mascotas {
	private String nombre;
	private int edad;
	private boolean estado;
	private String fechaNacimiento;
	
	
	
	public Mascotas(String nombre, int edad, boolean estado, String fechaNacimiento) {
		 this.setNombre(nombre);
		 this.setEdad(edad);
		 this.estado = estado;
		 this.fechaNacimiento =fechaNacimiento;	 
		
	}
	
	public Mascotas() {
		// TODO Auto-generated constructor stub
	}

	public abstract void muestra();
	
	
	public String cumpleaños() {
		return fechaNacimiento;
				
	}
	
	public boolean morir () {
		return estado;
		
	}
	
	public boolean habla() {
		return estado;
		
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	

}
