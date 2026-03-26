package appInventario;

public abstract class Perro extends Mascotas{
	private String raza;
	private boolean pulgas;

	public Perro(String nombre, int edad, boolean estado, String fechaNacimiento, String raza, boolean pulgas) {
		super(nombre, edad, estado, fechaNacimiento);
		this.raza = raza;
		this.pulgas = pulgas;
				
	}	
	
	public abstract boolean habla () ;
	
	public Perro() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public void muestra() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String toString() {
		return "Perro [raza=" + raza + ", pulgas=" + pulgas + "]";
	}
	

	
	

}
