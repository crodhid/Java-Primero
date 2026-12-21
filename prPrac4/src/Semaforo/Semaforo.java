package Semaforo;

public class Semaforo {

	private String color ;
	
	public Semaforo() {
		this.color = "Rojo";
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
	
	
	public boolean puedoPasar(){
		boolean estado = false;
		if (color == "Verde") {
			estado = true;
		}
		return estado;
	}
	
	@Override
	public String toString() {
		return "El semáforo esta en color: " + this.color;
	}
	
}
