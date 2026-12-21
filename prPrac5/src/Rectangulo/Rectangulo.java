package Rectangulo;

public class Rectangulo {

	private int ancho, alto;

	public Rectangulo(int ancho, int alto) {
		super();
		this.ancho = ancho;
		this.alto = alto;
	}
	
	public Rectangulo(int ancho) {
		this.ancho = ancho;
	}

	public Rectangulo() {
		this.ancho = 0;
		this.alto = 0;
	}

	public int getAncho() {
		return ancho;
	}

	public void setAncho(int ancho) {
		this.ancho = ancho;
	}

	public int getAlto() {
		return alto;
	}

	public void setAlto(int alto) {
		this.alto = alto;
	}
	
	
	//Devuelve el area del rectangulo
	public int area() {
		return this.ancho * this.alto;
	}
	
	//devuelve el perimetro del rectangulo
	public int perimetro() {
		return 2*(this.alto * this.ancho);
	}
	
	public void agrandarFactor(int factor) {
		if (factor < 0) {
			System.out.println("No se aceptan numeros negativos");
		}else {
			this.ancho = this.ancho + factor;
			this.alto = this.alto + factor;
		}
	}
	
	public void agrandarAmbos(int ancho, int alto) {
		if (ancho < 0 || alto < 0 ) {
			System.out.println("No se aceptan numeros negativos");
		}else {
			this.ancho += ancho;
			this.alto += alto;
		}
	}
	
	@Override
	public String toString() {
		return "Objeto tipo rectangulo	"
				+ "\nAncho: 20"
				+ "\nAlto: 18"; 
	}
	
}
