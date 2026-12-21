package prPrac18;

import javax.swing.*;
import java.awt.*;
import java.awt.dnd.DropTargetContext;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public class Ejercicio01 extends JFrame {

	private JTextField campoTexto;
	private JComboBox<String> comboBox;
	private JButton boton;
	private JList<String> lista;
	private JTextArea textArea ;
	public Ejercicio01() {
		Container gcp = getContentPane();

		JPanel panelPrincipal = new JPanel(new BorderLayout());


		//hago la parte del norte

		JPanel panelNorte = new JPanel();
		campoTexto = new JTextField();
		campoTexto.setPreferredSize(new Dimension(100,20));
		
		JLabel etiqueta = new JLabel("Una etiqueta");

		String [] arrayCombo = new String[10];
		for (int i = 0; i < arrayCombo.length; i++) {
			arrayCombo[i] = "Selecciona item #"+(i+1);
		}

		comboBox = new JComboBox<String>(arrayCombo);

		boton = new JButton("Botón");

		panelNorte.add(campoTexto);
		panelNorte.add(etiqueta);
		panelNorte.add(comboBox);
		panelNorte.add(boton);

		//hago el panel del centro
		String [] arrayList = new String[10];

		for (int i = 0; i < arrayList.length; i++) {
			arrayList[i] = "Lista item #" +(i+1);
		}

		lista = new JList<String>(arrayList);
		JScrollPane panelCentro = new JScrollPane(lista);

		//hago el panel del sur
		textArea = new JTextArea();

		
		JScrollPane panelSur = new JScrollPane(textArea);
		panelSur.setPreferredSize(new Dimension(100,100));

		//le asigno el listener a todos los componentes
		campoTexto.addFocusListener(new controlEventos());
		comboBox.addFocusListener(new controlEventos());
		boton.addFocusListener(new controlEventos());
		lista.addFocusListener(new controlEventos());
		textArea.addFocusListener(new controlEventos());
		
		//lo meto todo dentro del panel principal
		panelPrincipal.add(panelNorte, BorderLayout.NORTH);
		panelPrincipal.add(panelCentro, BorderLayout.CENTER);
		panelPrincipal.add(panelSur, BorderLayout.SOUTH);

		gcp.add(panelPrincipal);
	}

	public static void main(String[] args) {
		Ejercicio01 ventana = new Ejercicio01();
		ventana.setLocationRelativeTo(null);
		ventana.pack();
		ventana.setVisible(true);
	}

	class controlEventos implements FocusListener{

		@Override
		public void focusGained(FocusEvent e) {
			textArea.append("Foco ganado: " + e.getComponent() + "\n");

		}

		@Override
		public void focusLost(FocusEvent e) {
			textArea.append("Foco perdido: " + e.getComponent() + "\n");
		}

	}
}
