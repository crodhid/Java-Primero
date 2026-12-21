package prPrac3;

public class TestAlumno {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Alumno a1 = new Alumno("Pepe", 18, "1 daw");
		Alumno a2 = new Alumno("Antonio", 21, "2 daw");
		
		System.out.println("Alumno 1: " + a1.getNombre() + " Edad: " + a1.getEdad() + " Curso: " + a1.getCurso() + " ID: " + a1.getIdAlumno());
		System.out.println("Alumno 1: " + a2.getNombre() + " Edad: " + a2.getEdad() + " Curso: " + a2.getCurso() + " ID: " + a2.getIdAlumno());

		

		if (a1.isMayorEdad()) {
			System.out.println("Es mayor de edad");
		}else {
			System.out.println("Es menor de edad");
		}
		
		System.out.println(a1.costeMatricula());
		
	}

}
