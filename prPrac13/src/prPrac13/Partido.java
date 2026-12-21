package prPrac13;

import java.time.LocalDate;

public class Partido {

	private String nombreEquipo1, nombreEquipo2, resultado;
	private LocalDate fechaEncuentro;
	private int golesEquipoLocal, golesEquipoVisitante;
	public Partido(String nombreEquipo1, String nombreEquipo2, String resultado, String fechaEncuentro) {
		super();
		this.nombreEquipo1 = nombreEquipo1;
		this.nombreEquipo2 = nombreEquipo2;
		this.resultado = resultado;
		this.fechaEncuentro = LibreriaFechasJava8.convierteStringToLocalDate(fechaEncuentro);
		String [] miArraySplit = resultado.split("-");
		golesEquipoLocal = Integer.parseInt(miArraySplit[0]);
		golesEquipoVisitante = Integer.parseInt(miArraySplit[1]);
	}
	public String getNombreEquipo1() {
		return nombreEquipo1;
	}
	public void setNombreEquipo1(String nombreEquipo1) {
		this.nombreEquipo1 = nombreEquipo1;
	}
	public String getNombreEquipo2() {
		return nombreEquipo2;
	}
	public void setNombreEquipo2(String nombreEquipo2) {
		this.nombreEquipo2 = nombreEquipo2;
	}
	public String getResultado() {
		return resultado;
	}
	public void setResultado(String resultado) {
		this.resultado = resultado;
	}
	public LocalDate getFechaEncuentro() {
		return fechaEncuentro;
	}
	public void setFechaEncuentro(LocalDate fechaEncuentro) {
		this.fechaEncuentro = fechaEncuentro;
	}
	public int getGolesEquipoLocal() {
		return golesEquipoLocal;
	}
	public void setGolesEquipoLocal(int golesEquipoLocal) {
		this.golesEquipoLocal = golesEquipoLocal;
	}
	public int getGolesEquipoVisitante() {
		return golesEquipoVisitante;
	}
	public void setGolesEquipoVisitante(int golesEquipoVisitante) {
		this.golesEquipoVisitante = golesEquipoVisitante;
	}

	public char resultadoQuiniela() {
		if (golesEquipoLocal == golesEquipoVisitante) {
			return 'X';
		}else if (golesEquipoLocal > golesEquipoVisitante) {
			return '1';
		}else {
			return '2';
		}
	}

	@Override
	public String toString() {
		return nombreEquipo1 + " " + golesEquipoLocal + ", " + nombreEquipo2 + " " + golesEquipoVisitante;
	}

}
