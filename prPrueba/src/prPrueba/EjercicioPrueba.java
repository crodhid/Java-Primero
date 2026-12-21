package prPrueba;

import java.util.Scanner;

public class EjercicioPrueba {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int num;
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Dime la hora, tiene que estar entre 0 y 23");
		 num = sc.nextInt();
		 
		 if (num== 0) {
			System.out.println("Buenas noches");
		}else if (num >= 21 && num <= 23) {
			System.out.println("Buenas noches");
		}else if (num >= 6 && num <= 12) {
			System.out.println("Buenos dias");
		}else {
			System.out.println("Buenas tardes");
		}
		
	}

}
