package Coche;

public class Coche {

	private String modelo, fabricante;
	private Float precioSinIva;
	public byte porcentajeIva;
	
	public Coche() {
		
	}

	public Coche(String modelo, String fabricante, Float precioSinIva, byte porcentajeIva) {
		super();
		this.modelo = modelo;
		this.fabricante = fabricante;
		this.precioSinIva = precioSinIva;
		this.porcentajeIva = porcentajeIva;
	}

	public Coche(String modelo, String fabricante, Float precioSinIva) {
		super();
		this.modelo = modelo;
		this.fabricante = fabricante;
		this.precioSinIva = precioSinIva;
		this.porcentajeIva = 21;
	}
	
	public void consulta() {
		System.out.println("El modelo del coche es: " + this.modelo + " y el precio final es: " + precioReal());
	}
	
	public float precioReal() {
		float resultado;
		resultado = this.precioSinIva * (1+ ((float)this.porcentajeIva / 100));
		return resultado;
	}
	
	public void actualizarPrecioSinIva(float porcentajeSubidaPrecio) {
		
		precioSinIva = precioSinIva * (1 + ( porcentajeSubidaPrecio / 100));
	}

	@Override
	public String toString() {
		return "El coche de modelo: " + this.modelo + 
				"\n cuyo fabricante es: " + this.fabricante + 
				"\n su precio final es: " + precioReal();
	}
	
	
	
	
}
