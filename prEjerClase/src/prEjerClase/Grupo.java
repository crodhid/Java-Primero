package prEjerClase;

import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

public class Grupo {

	
	String [] arrayNombres = {"Juan", "María", "Sara", "Luis", "Francisco", "Victor", 
			"Ismael", "Noelia", "Andrés", "Silvia", "Samuel", "Natalia"};

	String [] arrayApellidos = {"García", "González", "Moreno", "Lobato", "Cuesta", "Jiménez",
			"Montilla", "Pozo", "Alarcón", "Ruiz", "López", "Figueroa", "Rico"};

	private List<Alumno> misAlumnos;

	/**
	 * Constructor en el cual pido capacidad de memoria para mi lista y genero 20 alumnos
	 * aleatorios
	 * @param n1
	 */
	public Grupo(int n1) {
		misAlumnos = new ArrayList<>();
		
		while (misAlumnos.size()<n1) {
			misAlumnos.add(new Alumno(arrayNombres[(int) (Math.random()*arrayNombres.length-1)], 
					arrayApellidos[(int) (Math.random()*arrayApellidos.length-1)], 
					(float) (Math.random()*10), (float) (Math.random()*10), (float) (Math.random()*10)));
		}
		
		
	}

	//Getters and Setters
	
	public List<Alumno> getMisAlumnos() {
		return misAlumnos;
	}

	public void setMisAlumnos(List<Alumno> misAlumnos) {
		this.misAlumnos = misAlumnos;
	}
	
	
	/**
	 * Método que me devuelve un array clásico con los alumnos suspensos
	 * @return
	 */
	public Alumno [] getSuspensos() {
		//Miro cuantos alumnos suspensos hay para pedir memoria para el array
		int cont = 0;
		for (Alumno elem : misAlumnos) {
			if (elem.getNotaMedia() < 5) {
				cont++;
			}
		}
		
		Alumno [] suspensos = new Alumno [cont];
		cont = 0;
		//Relleno el array con los alumnos suspensos
		for (Alumno elem2 : misAlumnos) {
			if (elem2.getNotaMedia()<5) {
				suspensos[cont] = elem2;
				cont++;
			}
		}
		return suspensos;
		
	}
	
	/**
	 * Método que me devuelve un conjunto ordenado de los alumnos aprobados con el 
	 * siguiente orden hecho en clase externa
	 * 1. Nota
	 * 2. Apellido
	 * 3. Nombre
	 * @return
	 */
	public SortedSet<Alumno> aprobadosOrdenados(){
		SortedSet<Alumno> alumnosOrdenados = new TreeSet<Alumno>(new OrdenAlumnosAprobados());
		
		for (Alumno elem : misAlumnos) {
			if (elem.getNotaMedia()>= 5) {
				alumnosOrdenados.add(elem);
			}
		}
		
		return alumnosOrdenados;
		
	}
	
	
	@Override
	public String toString() {
		misAlumnos.sort(null);
		String cad = "Lista de clase ordenada alfabéticamente \n";
		for (Alumno elem : misAlumnos) {
			cad += elem;
		}
		return cad;
	}
	
	
}
