package prPrac3;

public class Alumno {

	//Variables de clase
	private static long idProximoAlumno = 2900114500L;
	
	public static final float SEGUROESCOLARMENOR = 1.12F;
	public static final float SEGUROESCOLARMAYOR = 10.90F;
	
	
	//Variables de instancia
	private String nombre;
	private int edad;
	private String curso;
	private long idAlumno;
	
	
	
	//Constructor
	public Alumno(String nombre, int edad, String curso) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.curso = curso;
		this.idAlumno = ++idProximoAlumno;
	}

	public Alumno(String nombre, int edad) {
		this(nombre, edad, "Alumno sin asignar");
		/*this.nombre = nombre;
		this.edad = edad;
		this.curso = "Alumno sin asignar";*/
		
	}

//Getter and Setter
	public String getNombre() {return nombre;}
	public void setNombre(String nombre) {this.nombre = nombre;}
	public int getEdad() {return edad;}
	public void setEdad(int edad) {this.edad = edad;}
	public String getCurso() {return curso;}
	public void setCurso(String curso) {this.curso = curso;}
	public long getIdAlumno() {return idAlumno;}
	public void setIdAlumno(long idAlumno) {this.idAlumno = idAlumno;}
	
	
	
//ToString
	@Override
	public String toString() {
		return "Alumno [nombre=" + nombre + ", edad=" + edad + ", curso=" + curso + ", idAlumno=" + idAlumno + "]";
	}
	
	public boolean isMayorEdad() {
		boolean estado = false;
		if (this.edad >= 18) {
			estado = true;
		}
		return estado;
	}
	
	public float costeMatricula() {
		if (isMayorEdad()) {
			return SEGUROESCOLARMAYOR;
		}else {
			return SEGUROESCOLARMENOR;
		}
	}
	
}
