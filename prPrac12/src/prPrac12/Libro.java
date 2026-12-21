package prPrac12;

import java.util.List;

public class Libro implements Comparable<Libro>{

    private String codigo, titulo, nombreAutor;
    private List<String> personajes;

    public Libro(String codigo, String titulo ,String nombreAutor, List<String> personajes) {
        this.codigo = codigo;
        this.nombreAutor = nombreAutor;
        this.personajes = personajes;
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getNombreAutor() {
        return nombreAutor;
    }

    public void setNombreAutor(String nombreAutor) {
        this.nombreAutor = nombreAutor;
    }

    public List<String> getPersonajes() {
        return personajes;
    }

    public void setPersonajes(List<String> personajes) {
        this.personajes = personajes;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((codigo == null) ? 0 : codigo.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Libro other = (Libro) obj;
        if (codigo == null) {
            if (other.codigo != null)
                return false;
        } else if (!codigo.equals(other.codigo))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return codigo + ": " + titulo + "( escrito por " + nombreAutor + " " + personajes.toString() + " )";
    }

    
    @Override
    public int compareTo(Libro o) {
        return Integer.valueOf(this.codigo).intValue() - Integer.valueOf(o.getCodigo()).intValue();
        //Se le pone el intvalue para que me devuelva un int y no un INTEGER
        //sin el int value seria asi Integer.valueof(this.codigo).compareTo(Integer.valueof(o.getCodigo()));
    }

}
