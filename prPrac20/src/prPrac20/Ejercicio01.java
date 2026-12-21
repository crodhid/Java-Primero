package prPrac20;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Ejercicio01 extends JFrame{

	private JButton primero, segundo;
	private JLabel etiqueta;
	
	public Ejercicio01() {
		
		Container gcp = getContentPane();
		
		JPanel panelPrincipal = new JPanel(new GridLayout(3,1));
		
		
		primero = new JButton("Primero");
		segundo = new JButton("Segundo");
		etiqueta = new JLabel();
		
		panelPrincipal.add(primero);
		panelPrincipal.add(segundo);
		panelPrincipal.add(etiqueta);
		
		gcp.add(panelPrincipal);
		
		//añado los listener
		//se lo añado al boton que quiero que mientras tenga el foco pueda escribir
		primero.addKeyListener(new ControlEventos());
		
	}
	
	public static void main(String[] args) {
		Ejercicio01 ventana = new Ejercicio01();
		ventana.setLocationRelativeTo(null);
		ventana.pack();
		ventana.setVisible(true);
		
	}
	
	class ControlEventos implements KeyListener{

		@Override
		public void keyTyped(KeyEvent e) {

			etiqueta.setText(etiqueta.getText() + e.getKeyChar());
			if (e.getKeyChar() == '*') {
				System.exit(0);
			}
			
		}

		@Override
		public void keyPressed(KeyEvent e) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void keyReleased(KeyEvent e) {
			// TODO Auto-generated method stub
			
		}
		
	}
}
