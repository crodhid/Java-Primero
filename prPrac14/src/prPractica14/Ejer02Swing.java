package prPractica14;

import java.awt.BorderLayout;
import java.awt.Container;


import javax.swing.*;

public class Ejer02Swing {

	public static void main(String[] args) {
		
		//Crear contenedor
		JFrame f = new JFrame("Mi ventana");

		//Crear un objeto con el panel contenedor
		Container contenedor = f.getContentPane();

		contenedor.setLayout(new BorderLayout());

		//Creo los componentes
		JButton norte = new JButton("Norte") ;
		JButton sur = new JButton("Sur") ;
		JButton este = new JButton("Este") ;
		JButton oeste = new JButton("Oeste") ;
		JButton centro = new JButton("Centro") ;
		
		//Agrerarlos al contenedor
		contenedor.add(norte, BorderLayout.NORTH);
		contenedor.add(sur, BorderLayout.SOUTH);
		contenedor.add(este, BorderLayout.EAST);
		contenedor.add(oeste, BorderLayout.WEST);
		contenedor.add(centro, BorderLayout.CENTER);


		//Pedir ajuste de los componentes al contenedor
		f.pack();

		//Mostrar el contenedor
		f.setVisible(true);


		//Programar el evento de cierre de ventana
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

}
