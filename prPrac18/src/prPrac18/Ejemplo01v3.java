package prPrac18;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public class Ejemplo01v3 extends JFrame{

	// Variable de instancia
	private JLabel etiqueta;
	private JButton bSi, bNo;
	// Constructor
	public Ejemplo01v3()
	{
		// Poner título a la ventana
		super("Con actionListener");
		// Creo un objeto de tipo container con el método getContentPane()
		Container contentPane = this.getContentPane();
		// Establecer el gestor de esquemas
		contentPane.setLayout(new FlowLayout());
		// Crear los componentes
		bSi = new JButton("Si");
		bNo = new JButton("No");
		etiqueta = new JLabel("Pulsaciones");
		// Añadir los componentes al JFrame
		contentPane.add(etiqueta);
		contentPane.add(bSi);
		contentPane.add(bNo);
		
		// Añadir control a los botones (enlazar el componente event con
		// la interfaz que lo que programa)
		//Esta vez se le añade new controlboton porque esta dentro de otra clase interna n
		// no dentro de la misma
		bSi.addActionListener(new ControlBoton());
		bSi.addFocusListener(new ControlBoton());
		bNo.addActionListener(new ControlBoton());
		bNo.addFocusListener(new ControlBoton());
	}
	// Programa principal
	public static void main(String[] args) {
		Ejemplo01v3 ventana = new Ejemplo01v3();
		ventana.pack();
		ventana.setSize(new Dimension(400,150));
		ventana.setVisible(true);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	
	/**
	 * Hago una clase interna para controlar el control de los botones
	 */
	class ControlBoton implements ActionListener, FocusListener{

		// Método de la interfaz ActionListener
		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource()==bSi)
				etiqueta.setText("Si pulsado");
			else
				etiqueta.setText("No pulsado");
		}

		
		
		//Metodos para el focusevent
		//Aqui lo hacemos con el getcomponent pq sea el que sea lo pongo naranja y el otro
		// se desactiva
		@Override
		public void focusGained(FocusEvent e) {
			e.getComponent().setBackground(Color.ORANGE);
			
		}

		@Override
		public void focusLost(FocusEvent e) {
			e.getComponent().setBackground(null);
			
		}
		
	}
	
	


}
