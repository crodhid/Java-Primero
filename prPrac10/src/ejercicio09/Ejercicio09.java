package ejercicio09;

import java.util.SortedMap;
import java.util.TreeMap;

public class Ejercicio09 {
    public static void main(String[] args) {
        
        SortedMap<String,String> diccionario = new TreeMap<>();

        diccionario.put("Teclado", "Sirve para teclear por pantalla");
        diccionario.put("Raton", "Sirve para clickear en la pantalla");
        diccionario.put("Cascos", "Perifericos de entrada salida ");
        diccionario.put("Esterilla","Sirve para apoyar el raton" );

        System.out.println(diccionario);


    }
}
