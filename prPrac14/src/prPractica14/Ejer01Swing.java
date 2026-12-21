package prPractica14;

import java.awt.*;
import java.awt.FlowLayout;

import javax.swing.*;

public class Ejer01Swing {

	public static void main(String[] args) {
		
		//Crear contenedor
		JFrame f = new JFrame("Mi primer GUI");
		
		//Crear un objeto con el panel contenedor
		Container contenPane = f.getContentPane();
		
		contenPane.setLayout(new FlowLayout());
		
		//Crear los componentes adecuados
		JButton bSi = new JButton("Si");
		JButton bNo = new JButton("No");
		JLabel lNombre = new JLabel("Nombre");
		
		
		//Agrerarlos al contenedor
		contenPane.add(lNombre);
		contenPane.add(bSi);
		contenPane.add(bNo);
		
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
