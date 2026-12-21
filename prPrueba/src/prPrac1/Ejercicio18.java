package prPrac1;

import java.util.Scanner;

public class Ejercicio18 {

	public static void main(String[] args) {
		
		double x1,x2,x3,y1,y2,y3, s1,s2,s3, area, t;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime las coordenadas x e y del primer punto");
		
		x1 = sc.nextDouble();
		y1 = sc.nextDouble();
		
		System.out.println("Dime las coordenadas x e y del segundo punto");
		
		x2 = sc.nextDouble();
		y2 = sc.nextDouble();
		
		System.out.println("Dime las coordenadas x e y del tercer punto");
		
		x3 = sc.nextDouble();
		y3 = sc.nextDouble();
		
		s1 = Math.sqrt(Math.pow((x1-x2), 2) + Math.pow((y1 - y2), 2));
		s2 = Math.sqrt(Math.pow((x1-x3), 2) + Math.pow((y1 - y3), 2));
		s3 = Math.sqrt(Math.pow((x2-x3), 2) + Math.pow((y2 - y3), 2));
		
		t = (s1+s2+s3)/2;
		
		area = Math.sqrt(t*(t-s1)*(t-s2)*(t-s3));
		
		System.out.println("El área de tu triángulo es: " + area);
		
	}
}
