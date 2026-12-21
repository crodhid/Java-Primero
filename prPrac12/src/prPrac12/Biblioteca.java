package prPrac12;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class Biblioteca implements InterfazBiblioteca{
    private List<Usuario> usuariosDeLaBiblioteca;
    private SortedSet<Libro> librosDisponiblesOrdenadosPorCodigo;

    public Biblioteca(SortedSet<Libro> librosDisponiblesOrdenadosPorCodigo, List<Usuario> usuariosDeLaBiblioteca) {
        this.librosDisponiblesOrdenadosPorCodigo = new TreeSet<>(librosDisponiblesOrdenadosPorCodigo);
        this.usuariosDeLaBiblioteca = new ArrayList<>(usuariosDeLaBiblioteca);
    }

    //Getters and setters
    public List<Usuario> getUsuariosDeLaBiblioteca() {
        return usuariosDeLaBiblioteca;
    }

    public void setUsuariosDeLaBiblioteca(List<Usuario> usuariosDeLaBiblioteca) {
        this.usuariosDeLaBiblioteca = usuariosDeLaBiblioteca;
    }

    public SortedSet<Libro> getLibrosDisponiblesOrdenadosPorCodigo() {
        return librosDisponiblesOrdenadosPorCodigo;
    }

    public void setLibrosDisponiblesOrdenadosPorCodigo(SortedSet<Libro> librosDisponiblesOrdenadosPorCodigo) {
        this.librosDisponiblesOrdenadosPorCodigo = librosDisponiblesOrdenadosPorCodigo;
    }


    //Método que me permite añadir un usuario a la biblioteca
    @Override
    public boolean altaUsuario(Usuario usu){
        return usuariosDeLaBiblioteca.add(usu);
    }

    //Método que me permite añadir un libro a la biblioteca
    @Override
    public boolean altaLibro(Libro lib){
        return librosDisponiblesOrdenadosPorCodigo.add(lib);
    }

    //Método que mediante un título saque un libro de la biblioteca,
    //Lo he tenido que modificar con iterator porque no puedes ir recorriendo una lista mientras vas borrando
    @Override
    public Libro sacarLibro(String tit) {
        Libro resultado = null;
        boolean estado = false;
        Libro elem;
        Iterator<Libro> it = librosDisponiblesOrdenadosPorCodigo.iterator();

        while (it.hasNext() && estado == false) {
            elem = it.next();
            if (elem.getTitulo().equalsIgnoreCase(tit)) {
                resultado = elem;
                it.remove(); 
                estado = true;
            }
        }

        return resultado;
    }

    //Método que mediante el nombre del usuario devuelve null si no existe o el usuario si existe
    @Override
    public Usuario buscarUsuario(String nom) {
        Usuario resultado = null;
        for (Usuario elem : usuariosDeLaBiblioteca) {
            if(elem.getNombre().equalsIgnoreCase(nom)) {
                resultado = elem;
            }
        }
        return resultado;
    }

    //Método por el cual saco un libro de la lista de la biblioteca y lo introduzco en la lista de los usuarios
    @Override
    public boolean prestarLibro(String titulo, String nombre) {
        Libro resulLibro = sacarLibro(titulo);
        Usuario resulUsuario = buscarUsuario(nombre);
        if (resulLibro != null && buscarUsuario(nombre) != null) {
			return resulUsuario.sacaLibro(resulLibro);
		}else {
			return false;
		}
    }

    /**
     * Método que saca el libro de la coleccion del usuario y lo añade dentro de la coleccion de biblioteca
     */
    @Override
    public boolean devolverLibro(String titulo, String nombre) {
    	Usuario usu = buscarUsuario(nombre);
    	Libro libroADevolver = usu.devuelveLibro(titulo);
    	if (usu != null && libroADevolver != null) {
    		return altaLibro(libroADevolver);
		}else {
			return false;
		}
    }

    /**
     * Método que devuelve una lista con todos los libros disponibles dentro de la biblioteca
     */
    @Override
    public String librosDisponibles() {
    	String cad = "Libros disponibles: ";
    	for (Libro elem : librosDisponiblesOrdenadosPorCodigo) {
			cad += "\n " + elem.toString();
		}
    	return cad;
    }

    /**
     * Método que devuelve un string con todos los libros que esa persona tiene
     */
    @Override
    public String librosPrestadosUsuario(String nombre) {
    	Usuario usu = buscarUsuario(nombre);
    	String cad = "Libros sacados por el usuario: " + nombre;
    	if (usu != null) {
			for (Libro elem : usu.getListaLibrosSacados()) {
				cad += "\n " + elem.toString();
			}
		}
    	return cad;
    }

    /**
     * Método que a través de un título devuelve en una coleccion sortedset una copia de todos los libros disponibles
     * con ese título
     */
    @Override
    public SortedSet<Libro> copias(String titulo) {
    	SortedSet<Libro> copiasMetodo = new TreeSet<>();
    	for (Libro elem : librosDisponiblesOrdenadosPorCodigo) {
			if (elem.getTitulo().equalsIgnoreCase(titulo)) {
				copiasMetodo.add(elem);
			}
		}
    	return copiasMetodo;
    }

    //Método que devuelve una coleccion con todos los libros sacados por un usuario
    @Override
    public Set<Libro> getLibrosUsuario(String nomCli) {
    	Set<Libro> librosSacadosPorElUsuario = new HashSet<>();
    	Usuario buscaUsuario = buscarUsuario(nomCli);
    	if (buscaUsuario != null) {
			librosSacadosPorElUsuario.addAll(librosSacadosPorElUsuario);
			//El addall es que mete todos los items ya que viene desde collection como tal
		}
    	return librosSacadosPorElUsuario;
    }





}
