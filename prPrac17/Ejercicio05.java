import javax.swing.*;
import java.awt.*;
public class Ejercicio05 {

	public static void main(String[] args) {
		
		String numero = JOptionPane.showInputDialog("¿Escriba un número?");
		
		try {
			
			
			
			double num = Double.parseDouble(numero);
			
			
			JOptionPane.showMessageDialog(null, "El número introducido es: " + num);
			
			if (num == 100) {
				JOptionPane.showMessageDialog(null, "Enhorabuena, has obtenido un premio");
			}
			
			
		}catch (NullPointerException e) {
			JOptionPane.showMessageDialog(null, "Operación cancelada");
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "Dato incorrecto",
					 "Mensaje", JOptionPane.ERROR_MESSAGE);
		}
	}
}
