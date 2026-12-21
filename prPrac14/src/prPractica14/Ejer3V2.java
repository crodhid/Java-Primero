package prPractica14;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Ejer3V2 {

	public static void main(String[] args) throws InterruptedException {
		
		//Crear contenedor
		JFrame f = new JFrame("Mi ventana");

		//Crear un objeto con el panel contenedor
		Container contenPane = f.getContentPane();

		
		
		
		//Crear los componentes adecuados
		JButton bNorte = new JButton("Norte");
		JButton bSur = new JButton("Sur");
		JButton bEste = new JButton("Este");
		JButton bOesteArriba = new JButton("Arriba");
		JButton bOesteAbajo = new JButton("Abajo");
		JButton bCentro = new JButton("Centro");


		//Hago un gridlayout para la parte oeste
		JPanel panelOeste = new JPanel(new GridLayout(2,1));
		panelOeste.add(bOesteArriba);
		panelOeste.add(bOesteAbajo);

		//Agrerarlos al contenedor
		contenPane.add(bNorte, BorderLayout.NORTH);
		contenPane.add(bSur, BorderLayout.SOUTH);
		contenPane.add(bEste, BorderLayout.EAST);
		contenPane.add(panelOeste, BorderLayout.WEST);
		contenPane.add(bCentro, BorderLayout.CENTER);

		
		


		//Pedir ajuste de los componentes al contenedor
		f.pack();

		//Mostrar el contenedor
		f.setVisible(true);

		//Lo quito con el thread
		Thread.sleep(5000);
		bSur.setVisible(false);
		f.pack();
		

		//Programar el evento de cierre de ventana
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		
	}

}
