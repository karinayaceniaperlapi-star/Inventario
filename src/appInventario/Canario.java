package appInventario;

public class Canario extends Mascotas {
 
	private String color;
	private boolean canta;
	
	
	public Canario(String nombre, int edad, boolean estado, String fechaNacimiento, String color, boolean canta) {
		super(nombre,edad,estado,fechaNacimiento);
		this.color = color;
		this.canta = canta;
		
	}
	
	public Canario() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public void muestra() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String toString() {
		return "Canario [color=" + color + ", canta=" + canta + "]";
	}
	

}
