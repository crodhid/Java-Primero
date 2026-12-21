package ejercicio07;

import java.util.ArrayDeque;
import java.util.Deque;

public class BalanceoParentesis {

	public static void main(String[] args) {
		Deque<Character> pila = new ArrayDeque<>();
		
		String cad = "((2+4)*(8+5)";

		try {
			
			for(int cont = 0; cont < cad.length(); cont++) {
				if (cad.charAt(cont) == '(') {
					pila.push('(');
				}else if (cad.charAt(cont) == ')') {
					pila.pop();
				}
			}
			
			if (pila.isEmpty()) {
				System.out.println("Cadena bien balanceada en sus paréntesis");
			}else {
				System.out.println("Cadena mal balanceada en sus paréntesis");
			}
			
//			Character.isDigit(0)
//			Integer.valueOf(Character.getNumericValue(0))
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	
	}
	
}
