package prPrac19;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

public class Ejercicio02 extends JFrame{

	private JLabel primero, segundo;
	
	public Ejercicio02() {
		
		Container gcp = getContentPane();
		
		JPanel panelPrincipal = new JPanel();
		
		primero = new JLabel("000");
		
		segundo = new JLabel("000");
		
		panelPrincipal.add(primero);
		panelPrincipal.add(segundo);
		
		gcp.add(panelPrincipal);
		
		//añado los listener
		gcp.addMouseMotionListener(new ControlEventos());
		
	}
	
	public static void main(String[] args) {
		Ejercicio02 ventana = new Ejercicio02();
		ventana.setLocationRelativeTo(null);
		ventana.pack();
		ventana.setVisible(true);
	}
	
	class ControlEventos implements MouseMotionListener{

		@Override
		public void mouseDragged(MouseEvent e) {
			
			primero.setForeground(Color.BLUE);
			segundo.setForeground(Color.BLUE);
			primero.setText(String.valueOf(e.getX()));
			segundo.setText(String.valueOf(e.getY()));
			
		}

		@Override
		public void mouseMoved(MouseEvent e) {
			primero.setForeground(Color.red);
			segundo.setForeground(Color.red);
			primero.setText(String.valueOf(e.getX()));
			segundo.setText(String.valueOf(e.getY()));
			
		}
		
	}
	
	
}
