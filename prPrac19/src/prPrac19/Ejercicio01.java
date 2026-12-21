package prPrac19;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class Ejercicio01 extends JFrame{

	private JButton bBienvenido;
	private JLabel lEtiquetaEventos;
	
	
	public Ejercicio01() {
		
		Container gcp = getContentPane();
		
		setTitle("Prueba eventos de ratón");
		
		
		bBienvenido = new JButton("Bienvenido");
		bBienvenido.setBackground(Color.cyan);
		
		JPanel panelBoton = new JPanel();
		
		bBienvenido.setPreferredSize(new Dimension(125,150));
		
		panelBoton.add(bBienvenido);
		panelBoton.setPreferredSize(new Dimension(100,100));
		
		JPanel panelPrincipal = new JPanel(new BorderLayout());
		
		panelPrincipal.setBorder(new EmptyBorder(10,20,10,20));
		
		
		lEtiquetaEventos = new JLabel("Por defecto", JLabel.CENTER);	
		
		panelPrincipal.add(panelBoton, BorderLayout.CENTER);
		panelPrincipal.add(lEtiquetaEventos, BorderLayout.SOUTH);
		
		gcp.add(panelPrincipal);
		
		//Añado los listener
		bBienvenido.addMouseListener(new ControlEventos());
		
	}
	
	public static void main(String[] args) {
		Ejercicio01 ventana = new Ejercicio01();
		ventana.setLocationRelativeTo(null);
		ventana.pack();
		ventana.setVisible(true);
	}
	
	class ControlEventos implements MouseListener {

		@Override
		public void mouseClicked(MouseEvent e) {
			lEtiquetaEventos.setText("Botón pulsado y soltado (clicked)");
			
		}

		@Override
		public void mousePressed(MouseEvent e) {
			lEtiquetaEventos.setText("Botón pulsado en posición " + e.getX() + "," + e.getY());
		}

		@Override
		public void mouseReleased(MouseEvent e) {
			lEtiquetaEventos.setText("Botón soltado en posición " + e.getX() + "," + e.getY());
			
		}

		@Override
		public void mouseEntered(MouseEvent e) {
			lEtiquetaEventos.setText("Entro en el botón con el ratón");
			
		}

		@Override
		public void mouseExited(MouseEvent e) {
			lEtiquetaEventos.setText("Salgo del botón con el ratón");
			
		}
		
	}
	
}
