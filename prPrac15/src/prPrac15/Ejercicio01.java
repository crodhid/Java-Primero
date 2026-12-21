package prPrac15;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.Border;

public class Ejercicio01 extends JFrame{


		public Ejercicio01() {
			
			Container contenedor = this.getContentPane();
			
			
			//Preparo el panel de la izquierda
			JButton boton1 = new JButton("Botón 1");
			JButton boton2 = new JButton("Botón 2");
			JPanel izquierda = new JPanel(new GridLayout(2,1));
			izquierda.add(boton1);
			izquierda.add(boton2);
			
			//Preparo el panel del centro
			JLabel etiqueta = new JLabel("Etiqueta", JLabel.CENTER);
			JTextArea texto = new JTextArea();
			texto.setPreferredSize(new Dimension(100,100));
			JPanel centro = new JPanel(new BorderLayout());
			JScrollPane scroll = new JScrollPane(texto);
			centro.add(etiqueta, BorderLayout.NORTH);
			centro.add(scroll, BorderLayout.CENTER);
			
			
			//Preparo el panel de la derecha
			//Tengo que hacer un array con los datos para despues meterlos en el jlist en su constructor
			String [] lista = new String [10];
			for (int i = 0; i < lista.length; i++) {
				lista[i] = "Item número " + (i+1);
			}
			
			JList<String> panelLista = new JList<>(lista);
			JScrollPane scrollDerecha = new JScrollPane(panelLista);
			
			
			//Preparo el panel del sur
			JTextField textoSur = new JTextField();
			textoSur.setPreferredSize(new Dimension(100,30));
			JCheckBox checkSur = new JCheckBox("Checkbox");
			
			//preparo el jcombobox que es como el jlist
			String [] arrayComboBox = new String [10];
			for (int i = 0; i < arrayComboBox.length; i++) {
				arrayComboBox[i] = "Opción: " + (i+1); 
			}
			
			JComboBox<String> listaComboBox = new JComboBox<String>(arrayComboBox);
			
			//No le especifico el gestor ya que coge por defecto el flowlayout
			JPanel sur = new JPanel();
			sur.add(textoSur);
			sur.add(checkSur);
			sur.add(listaComboBox);
			
			contenedor.add(izquierda, BorderLayout.WEST);
			contenedor.add(centro, BorderLayout.CENTER);
			contenedor.add(scrollDerecha, BorderLayout.EAST);
			contenedor.add(sur, BorderLayout.SOUTH);
			
		}
		
		public static void main(String[] args) {
			Ejercicio01 ejer1 = new Ejercicio01();
			
			//Pedir ajuste de los componentes al contenedor
			ejer1.pack();

			//Mostrar el contenedor
			ejer1.setVisible(true);


			//Programar el evento de cierre de ventana
			ejer1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		}
		
	
		
	
}
