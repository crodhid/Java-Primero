package prPractica14;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class Ejer04   {

	public static void main(String[] args) {
		
		//Crear contenedor
		JFrame f = new JFrame("Mi primer GUI");

		//Crear un objeto con el panel contenedor
		Container contenPane = f.getContentPane();

		//Creo los botones
		JButton bNorte = new JButton("Norte");
		JButton bSur = new JButton("Sur");
		JButton bEste = new JButton("Este");
		JRadioButton bOesteArriba = new JRadioButton("Hombre",false);
		JRadioButton bOesteAbajo = new JRadioButton("Mujer",true);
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

		//Dimensionar el contenedor (opcional)
		f.setSize(400,200);


		//Pedir ajuste de los componentes al contenedor
		f.pack();

		//Mostrar el contenedor
		f.setVisible(true);


		//Programar el evento de cierre de ventana
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	


}

