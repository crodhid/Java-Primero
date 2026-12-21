package ejercicio07;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class ExpresionPostFija {

	public static void main(String[] args) {

		//Postfijo tiene una estructura asi = 5322*+*76-21*+-
		//Esto hace 1. 5*3 = 8
		// 2. 8+2 = 10
		//3. 10*2 = 20
		//4. 20-7 = 13
		// 5. 13 y me quedo atascao
		
		String cad = "";
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce una cadena formato postfijo");
		cad = "5322*+*76-21*+-";
		34 - (1)
		int num1 = 0, num2 = 0;
		Deque<Integer> pila = new ArrayDeque<>();
		
		for(int cont = 0; cont < cad.length(); cont++) {
			if(Character.isDigit(cad.charAt(cont))){
				pila.push(Character.getNumericValue(cad.charAt(cont)));
			}else{
				num1 = pila.pop();
				num2 = pila.pop();
				pila.push(operacion(num1, num2, cad.charAt(cont)));
			}

		}
		
		System.out.println(pila);
	}

	//Hago un método para lo del signo de la operacion
    private static int operacion(int num2, int num1, char signo) {
		int num = 0;
		switch (signo) {
			case '+': num = num1 + num2; break;
			case '-': num = num1 - num2; break;
			case '/': num = num1 / num2; break;
			case '*': num = num1 * num2; break;
				
			default: System.out.println("Erroneo");
		}

		return num;
	}

}
