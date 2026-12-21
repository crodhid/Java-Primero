package prPrac13;

import java.util.Objects;

public class Equipo implements Comparable<Equipo>{

	//Variables de instancia
	private String nombreEquipo;
	private int partidosGanados, partidosPerdidos, partidosEmpatados, golesMarcados, golesRecibidos;
	
	
	public Equipo(String nombreEquipo, int partidosGanados, int partidosPerdidos, int partidosEmpatados,
			int golesMarcados, int golesRecibidos) {
		super();
		this.nombreEquipo = nombreEquipo;
		this.partidosGanados = partidosGanados;
		this.partidosPerdidos = partidosPerdidos;
		this.partidosEmpatados = partidosEmpatados;
		this.golesMarcados = golesMarcados;
		this.golesRecibidos = golesRecibidos;
	}


	public String getNombreEquipo() {
		return nombreEquipo;
	}


	public void setNombreEquipo(String nombreEquipo) {
		this.nombreEquipo = nombreEquipo;
	}


	public int getPartidosGanados() {
		return partidosGanados;
	}


	public void setPartidosGanados(int partidosGanados) {
		this.partidosGanados = partidosGanados;
	}


	public int getPartidosPerdidos() {
		return partidosPerdidos;
	}


	public void setPartidosPerdidos(int partidosPerdidos) {
		this.partidosPerdidos = partidosPerdidos;
	}


	public int getPartidosEmpatados() {
		return partidosEmpatados;
	}


	public void setPartidosEmpatados(int partidosEmpatados) {
		this.partidosEmpatados = partidosEmpatados;
	}


	public int getGolesMarcados() {
		return golesMarcados;
	}


	public void setGolesMarcados(int golesMarcados) {
		this.golesMarcados = golesMarcados;
	}


	public int getGolesRecibidos() {
		return golesRecibidos;
	}


	public void setGolesRecibidos(int golesRecibidos) {
		this.golesRecibidos = golesRecibidos;
	}
	
	public int partidosJugados() {
		return partidosEmpatados + partidosGanados + partidosPerdidos;
	}
	
	public int calculaPuntos() {
		return partidosEmpatados + (partidosGanados * 3);
	}


	public void sumaPartidosGanados(int cant) {
		this.partidosGanados += cant;
	}
	
	public void sumaPartidosEmpatados(int cant) {
		this.partidosEmpatados += cant;
	}
	
	public void sumaPartidosPerdidos(int cant) {
		this.partidosPerdidos += cant;
	}
	
	public void sumaGolesFavor(int cant) {
		this.golesMarcados += cant;
	}
	
	public void sumaGolesContra(int cant) {
		this.golesRecibidos += cant;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(nombreEquipo);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Equipo other = (Equipo) obj;
		return this.nombreEquipo.equalsIgnoreCase(other.nombreEquipo);
	}


	@Override
	public int compareTo(Equipo o) {
		return this.nombreEquipo.compareToIgnoreCase(o.getNombreEquipo());
	}
	
	@Override
	public String toString() {
		return nombreEquipo.toUpperCase() +
				"\n\tPartidos jugados: " + partidosJugados() +
				"\n\tPartidos ganados: " + partidosGanados +
				"\n\tPartidos empatados: " + partidosEmpatados +
				"\n\tPartidos perdidos: " + partidosPerdidos +
				"\n\tGoles a favor: " + golesMarcados +
				"\n\tGoles en contra" + golesRecibidos +
				"\n\tPuntos acumulados: " + calculaPuntos();
	}
	
	public String toStringLineal() {
		return partidosJugados() + " " + partidosGanados + " " + partidosEmpatados + " " + partidosPerdidos + " " +
				golesMarcados + " " + golesRecibidos + " " + calculaPuntos() + " " + nombreEquipo.toUpperCase(); 
	}
	
	
	
}
