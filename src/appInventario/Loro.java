package appInventario;

public class Loro extends Mascotas {
 
	private String origen;
	private boolean habla;
	private boolean volar;
	
	public Loro(String nombre, int edad, boolean estado, String fechaNacimiento,String origen, boolean habla, boolean volar) {
	       super(nombre,edad, estado, fechaNacimiento);
	       this.origen = origen;
	       this.habla = habla;
	       this.volar = volar;
	}
		public Loro() {
		// TODO Auto-generated constructor stub
	}
		@Override
		public void muestra() {
			// TODO Auto-generated method stub
			
		}
		@Override
		public String toString() {
			return "Loro [origen=" + origen + ", habla=" + habla + ", volar=" + volar + "]";
		}
		
		
	
}
