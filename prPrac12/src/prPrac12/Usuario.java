package prPrac12;
import java.util.Iterator;
import java.util.Objects;
import java.util.SortedSet;
import java.util.TreeSet;

public class Usuario implements InterfazUsuario{
    private static final int LIMITELIBROS = 10;
	//Variables de instancia
    private String nombre;
    private SortedSet<Libro> listaLibrosSacados;

    //Constructor en el que yo inicializo mi coleccion a treeset
    public Usuario(String nombre) {
        this.nombre = nombre;
        listaLibrosSacados = new TreeSet<Libro>();
    }

    //Getters and setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public SortedSet<Libro> getListaLibrosSacados() {
        return listaLibrosSacados;
    }

    public void setListaLibrosSacados(SortedSet<Libro> listaLibrosSacados) {
        this.listaLibrosSacados = listaLibrosSacados;
    }

    //Método que mete un libro en la coleccion de libros sacados por el usuario, lo compruebo con el booleano de si puede sacar mas libros
    @Override
    public boolean sacaLibro(Libro lib) {
        if(puedeSacarMasLibros()){
            return this.listaLibrosSacados.add(lib);
        }else{
            return false;
        }
    }
    

    @Override
    public int cantidadLibrosSacados() {
        return listaLibrosSacados.size();
    }

    //Método que mira si puede sacar mas libros el usuario o no, si hay 10 no se puede sacar más
    @Override
    public boolean puedeSacarMasLibros() {
        return cantidadLibrosSacados() < LIMITELIBROS;
    }

    //Método que compara los títulos de dentro de mi coleccion, si el título coincide con el de dentro de mi colección
    //Lo saco y lo guardo en una auxiliar para mostrarlo. Si no coincide devuelvo null
    @Override
    public Libro devuelveLibro(String tit) {

        Libro auxiliar = null;
        Iterator<Libro> i = listaLibrosSacados.iterator();
        Boolean encontrado = false;
        if(cantidadLibrosSacados() == 0){
            return null;
        }else{

        	while (encontrado == false && i.hasNext()) {
        		auxiliar = i.next();
        	}
				if (auxiliar.getTitulo().equalsIgnoreCase(tit)) {
					encontrado = true;
					i.remove();
				}
			}
        	
        if (encontrado == false) {
			return null;
		}else {
			return auxiliar;
		}
        
    }
    
    
    
    
    
    @Override
	public int hashCode() {
		return Objects.hash(nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		return this.nombre.equalsIgnoreCase(other.getNombre());
	}

	//ToString con el nombre del usuario y el titulo de los libros nada más
    @Override
    public String toString(){
        String cad = nombre + " (";
        for (Libro elem : listaLibrosSacados) {
            cad += elem.getTitulo() +"; ";
        }
        return cad;
    }
    
}
