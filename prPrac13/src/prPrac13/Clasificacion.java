package prPrac13;

import java.time.LocalDate;
import java.util.*;

public class Clasificacion {
	
	private SortedSet<Equipo> miListaEquipos;
	private List<Partido> miListaPartidos;
	
	public Clasificacion(SortedSet<Equipo> miListaEquipos, List<Partido> miListaPartidos) {
		super();
		this.miListaEquipos = miListaEquipos;
		this.miListaPartidos = miListaPartidos;
	}
	
	//Método que añade un equipo a mi lista
	public boolean añadeEquipo(Equipo e) {
		return miListaEquipos.add(e);
	}
	
	//Método que añade un partido y tengo que actualizar todo los equipos mediante los partidos
	public boolean añadePartido(Partido p) {
		Equipo equipoLocal = buscaEquipoPorNombre(p.getNombreEquipo1());
		Equipo equipoVisitante = buscaEquipoPorNombre(p.getNombreEquipo2());
		if ((equipoLocal.equals(equipoVisitante)) || ((equipoLocal == null) || (equipoVisitante == null))) {
			return false;
		}
		
		/**
		 * Con este switch comparo con mi método dentro de partido de quiniela
		 * 1 = gana local
		 * 2 = gana visitante
		 * X = empate
		 */
		switch (p.resultadoQuiniela()) {
	    case '1' -> {
	        equipoLocal.sumaPartidosGanados(1);
	        equipoVisitante.sumaPartidosPerdidos(1);
	    }
	    case '2' -> {
	        equipoVisitante.sumaPartidosGanados(1);
	        equipoLocal.sumaPartidosPerdidos(1);
	    }
	    case 'X' -> {
	        equipoLocal.sumaPartidosEmpatados(1);
	        equipoVisitante.sumaPartidosEmpatados(1);
	    }
	}
		
		//Sumo goles en contra y a favor del local
		equipoLocal.sumaGolesFavor(p.getGolesEquipoLocal());
		equipoLocal.sumaGolesContra(p.getGolesEquipoVisitante());
		
		//Sumo goles en contra y a favor del visitante
		equipoVisitante.sumaGolesFavor(p.getGolesEquipoVisitante());
		equipoVisitante.sumaGolesContra(p.getGolesEquipoLocal());
		
		return true;
	}
	
	//Método que me permite buscar el equipo mediante el nombre
	private Equipo buscaEquipoPorNombre(String nombre) {
		Iterator<Equipo> itera = miListaEquipos.iterator();
		Equipo e = null;
		boolean estado = false;
		while (itera.hasNext() && estado == false) {
			e = itera.next();
			if (e.getNombreEquipo().equalsIgnoreCase(nombre)) {
				estado = true;
			}
		}
		
		if (estado) {
			return e;
		}else {
			return null;
		}
		
	}
	
	/**
	 * Método que me devuelve todos los partidos que se han jugado en la fecha dada
	 * @param fecha
	 * @return
	 */
	public String partidosJugadosEnFechaConcreta(String fecha) {
		LocalDate fechaAComprobar = LibreriaFechasJava8.convierteStringToLocalDate(fecha);
		String cad = "Partidos jugados el " + fecha;
		for (Partido partido : miListaPartidos) {
			if (partido.getFechaEncuentro().equals(fechaAComprobar)) {
				cad+= partido.toString();
			}
		}
		return cad;
	}
	
	
	private SortedSet<Equipo> ordenaPorPuntosParaToString(){
		SortedSet<Equipo> listaOrdenadaPorPuntos = new TreeSet<>(new OrdenaPorPuntos());
		listaOrdenadaPorPuntos.addAll(miListaEquipos);
		return listaOrdenadaPorPuntos;
	}
	
	@Override
	public String toString() {
		SortedSet<Equipo> listaParaToString = new TreeSet<>(ordenaPorPuntosParaToString());
		
		String cad = getClass().getName().toUpperCase() 
				+"\n\tPJ \tPG \tPE \tPP \tGF \tGC \tPuntos \tEquipo";
		for (Equipo equipo : listaParaToString) {
			cad+= "\n\t" + equipo.partidosJugados() + "\t" + equipo.getPartidosGanados() 
			+"\t" + equipo.getPartidosEmpatados() + "\t" + equipo.getPartidosPerdidos()+
			"\t" + equipo.getGolesMarcados() +"\t" + equipo.getGolesRecibidos() + 
			"\t" + equipo.calculaPuntos() + "\t" + equipo.getNombreEquipo();
		}
		
		return cad;
	}
	
	
	
}
