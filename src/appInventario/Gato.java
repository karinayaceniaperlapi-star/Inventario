package appInventario;

public class Gato extends Mascotas {

	private String color;
	private boolean peloLargo;
	
	public Gato (String nombre, int edad, boolean estado, String fechaNacimiento, String color, boolean peloLargo) {
		
	
	super(nombre, edad, estado, fechaNacimiento);
	this.color = color;
	this.peloLargo = peloLargo;
	
	}
	
	public Gato() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public void muestra() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String toString() {
		return "Gato [color=" + color + ", peloLargo=" + peloLargo + "]";
	}
	

}
