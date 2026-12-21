package ejercicio06;

import java.util.Comparator;

public class OrdenaEdad implements Comparator<Alumno>{

    @Override
    public int compare(Alumno o1, Alumno o2) {
        
        return LibreriaFechasJava8.getEdad(o1.getFecNac2()) - LibreriaFechasJava8.getEdad(o2.getFecNac2());

    }

		
	
}
