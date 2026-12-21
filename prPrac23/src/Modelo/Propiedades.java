package Modelo;

import java.util.Objects;

public class Propiedades implements Comparable<Propiedades>{
    private String codigoProp, direccion, descripcionSobrePropiedad;
    private  TipoPropiedad tipoProp;
    private double metrosCuadrados, precio;

    public Propiedades(String codigoProp, String descripcionSobrePropiedad, String direccion, double metrosCuadrados, double precio, TipoPropiedad tipoProp) {
        this.codigoProp = codigoProp;
        this.descripcionSobrePropiedad = descripcionSobrePropiedad;
        this.direccion = direccion;
        this.metrosCuadrados = metrosCuadrados;
        this.precio = precio;
        this.tipoProp = tipoProp;
    }

    public String getCodigoProp() {
        return codigoProp;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getDescripcionSobrePropiedad() {
        return descripcionSobrePropiedad;
    }

    public TipoPropiedad getTipoProp() {
        return tipoProp;
    }

    public double getMetrosCuadrados() {
        return metrosCuadrados;
    }

    public double getPrecio() {
        return precio;
    }

    public void setCodigoProp(String codigoProp) {
        this.codigoProp = codigoProp;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setDescripcionSobrePropiedad(String descripcionSobrePropiedad) {
        this.descripcionSobrePropiedad = descripcionSobrePropiedad;
    }

    public void setTipoProp(TipoPropiedad tipoProp) {
        this.tipoProp = tipoProp;
    }

    public void setMetrosCuadrados(double metrosCuadrados) {
        this.metrosCuadrados = metrosCuadrados;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    

    public double beneficio(){
        return (precio * 0.0075) + 150;
    }


    
    
    
    @Override
	public int hashCode() {
		return Objects.hash(codigoProp);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Propiedades other = (Propiedades) obj;
		return Objects.equals(codigoProp, other.codigoProp);
	}

	@Override
    public String toString() {
        return "\n" + tipoProp.getDescripcion().toUpperCase() +
        		//"\n\tBeneficio obtenido: " + beneficio() +
        		"\n\tCódigo: " + codigoProp +
        		"\n\tSuperficie: " + metrosCuadrados + " metros cuadrados"+
        		"\n\tDescripción: "+  descripcionSobrePropiedad +
        		"\n\tDirección: " + direccion +
        		"\n\tPrecio: " + precio;
    }

	@Override
	public int compareTo(Propiedades o) {
		return Integer.valueOf(this.getCodigoProp()).compareTo(Integer.valueOf(o.getCodigoProp()));
	}
    
}
