package appInventario;

public abstract class Aves {

	private String pico;
	private boolean vuela;

	
	
	public Aves() {
		// TODO Auto-generated constructor stub
	}
	
	public Aves(String pico, boolean vuela) {
		
		this.pico = pico;
		this.vuela =vuela;
		
	}
	
	public boolean volar() {
		return vuela;
		
	}

	/**
	 * @return the pico
	 */
	public String getPico() {
		return pico;
	}

	/**
	 * @param pico the pico to set
	 */
	public void setPico(String pico) {
		this.pico = pico;
	}

	/**
	 * @return the vuela
	 */
	public boolean isVuela() {
		return vuela;
	}

	/**
	 * @param vuela the vuela to set
	 */
	public void setVuela(boolean vuela) {
		this.vuela = vuela;
	}

	
	

}
