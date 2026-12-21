package ejercicio08;

import java.util.*;

public class Ejercicio08 {
    public static void main(String[] args) {
        
        //Defino mi lista set
        Set<Integer> miListaNumeros = new HashSet<Integer>();
        int contador = 0;

        //Lo relleno como el set que no permite duplicados y voy sumando con el contador
        while(contador!= 50){
            if(miListaNumeros.add((int)(Math.random()*50+1))){
                contador++;
            }
        }
        System.out.println(miListaNumeros);
    }
}
