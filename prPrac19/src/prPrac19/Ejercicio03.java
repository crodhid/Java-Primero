package prPrac19;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class Ejercicio03 extends JFrame{

	private JCheckBox melon, naranja, platano, manzana;
	private JTextArea textArea;
	
	public Ejercicio03() {
		
		Container gcp = getContentPane();
		
		JPanel panelPrincipal = new JPanel(new BorderLayout());
		
		
		//hago el panel de la izquierda
		JPanel panelCentroIzquierda = new JPanel(new GridLayout(4,1));
		melon = new JCheckBox("Melón");
		naranja = new JCheckBox("Naranja");
		platano = new JCheckBox("Platano");
		manzana = new JCheckBox("Manzana");
		
		panelCentroIzquierda.add(melon);
		panelCentroIzquierda.add(naranja);
		panelCentroIzquierda.add(platano);
		panelCentroIzquierda.add(manzana);
		
		textArea = new JTextArea();
		
		JScrollPane panelCentroDerecha = new JScrollPane(textArea);
		panelCentroDerecha.setPreferredSize(new Dimension(200,200));
	
		JPanel panelCentro = new JPanel();
		
		panelCentro.add(panelCentroIzquierda);
		panelCentro.add(panelCentroDerecha);
		
		panelPrincipal.add(panelCentro, BorderLayout.CENTER);
		
		gcp.add(panelPrincipal);
		
		//añado los listener
		melon.addItemListener(new ControlEventos());
		naranja.addItemListener(new ControlEventos());
		platano.addItemListener(new ControlEventos());
		manzana.addItemListener(new ControlEventos());
		
	}
	
	public static void main(String[] args) {
		Ejercicio03 ventana = new Ejercicio03();
		ventana.setLocationRelativeTo(null);
		ventana.pack();
		ventana.setVisible(true);
	}
	
	class ControlEventos implements ItemListener{

		@Override
		public void itemStateChanged(ItemEvent e) {
			//le hago un casteo al objeto que me llega para poder trabajar con el
			JCheckBox objeto = (JCheckBox) e.getSource();
			
			textArea.append("\nComponente: " + objeto.getText());
			textArea.append("\nEstado actual: " + objeto.isEnabled());
			textArea.append("\nEstado actual: " + e.getStateChange());
			textArea.append("\n" + (objeto.isSelected()?"Seleccionado":"No seleccionado"));
		}
		
	}
}
