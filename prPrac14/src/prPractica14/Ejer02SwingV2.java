package prPractica14;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;

import javax.swing.*;

public class Ejer02SwingV2 {

	public static void main(String[] args) {
		
		//Crear contenedor
		JFrame f = new JFrame("Mi ventana");

		//Crear un objeto con el panel contenedor
		Container contenedor = f.getContentPane();


		//Especificar un espaciado entre componentes al gestor de esquemas
		contenedor.setLayout(new BorderLayout(10,30));
		
		//Crear los componentes adecuados
		JButton bNorte = new JButton("Norte");
		JButton bSur = new JButton("Sur");
		JButton bEste = new JButton("Este");
		JButton bOeste = new JButton("Oeste");
		JButton bCentro = new JButton("Centro");
		
		//Creo un panel para el boton del centro
		JPanel panelCentro = new JPanel();
		bCentro.setBackground(Color.red);
		bCentro.setForeground(Color.white);
		panelCentro.add(bCentro);
		bCentro.setPreferredSize(new Dimension(100,100));
		

		//Agrerarlos al contenedor
		contenedor.add(bNorte, BorderLayout.NORTH);
		contenedor.add(bSur, BorderLayout.SOUTH);
		contenedor.add(bEste, BorderLayout.EAST);
		contenedor.add(bOeste, BorderLayout.WEST);
		contenedor.add(panelCentro, BorderLayout.CENTER);


		
		
		//Pedir ajuste de los componentes al contenedor
		f.pack();

		//Mostrar el contenedor
		f.setVisible(true);

		//Bloquear cambio de tamaño de la ventana
		f.setResizable(false);
		
		//Programar el evento de cierre de ventana
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

}
