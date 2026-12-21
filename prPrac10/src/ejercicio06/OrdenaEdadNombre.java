package ejercicio06;

import java.util.Comparator;

public class OrdenaEdadNombre implements Comparator<Alumno> {
    @Override
    public int compare(Alumno o1, Alumno o2) {
        int comparar = LibreriaFechasJava8.getEdad(o1.getFecNac2()) - LibreriaFechasJava8.getEdad(o2.getFecNac2());
        if(comparar!=0){
            return comparar;
        }
        comparar = o1.getNombre().compareTo(o2.getNombre());
        return comparar;
    }
    
}
