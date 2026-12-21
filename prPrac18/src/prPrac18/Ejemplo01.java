package prPrac18;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejemplo01 extends JFrame implements ActionListener{

	// Variable de instancia
	private JLabel etiqueta;
	private JButton bSi, bNo;
	// Constructor
	public Ejemplo01()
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
		bSi.addActionListener(this);
		bNo.addActionListener(this);
	}
	// Programa principal
	public static void main(String[] args) {
		Ejemplo01 ventana = new Ejemplo01();
		ventana.pack();
		ventana.setSize(new Dimension(400,150));
		ventana.setVisible(true);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	// Método de la interfaz ActionListener
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource()==bSi)
			etiqueta.setText("Si pulsado");
		else
			etiqueta.setText("No pulsado");
	}


}
