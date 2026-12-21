package prPrac21;

import javax.swing.*;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejercicio02 extends JFrame{

	private JOptionPane panelCambio;
	private JTextField monedaHacerCambios;
	private Double num, dineroAModificar;
	private JButton euros, desglosar, dolares;
	private JTextArea textoAbajo;
	private JLabel etiqueta;

	public Ejercicio02() {

		Container gcp = getContentPane();
		String numeroAParsear = JOptionPane.showInputDialog("Indique cambio a dolar");

		//hago el parseo a dolar
		try {

			num = Double.parseDouble(numeroAParsear);

		} catch (NullPointerException e) {
			num = 1.0;
		} catch (NumberFormatException e) {
			num = 1.0;
		}


		//empiezo a hacer mi interfaz

		JPanel panelPrincipal = new JPanel(new BorderLayout());

		//hago el panel del norte
		JPanel panelNorte = new JPanel();
		etiqueta = new JLabel("Visor de resultado", JLabel.CENTER);
		monedaHacerCambios = new JTextField();
		monedaHacerCambios.setPreferredSize(new Dimension(90,30));
		panelNorte.add(etiqueta);
		panelNorte.add(monedaHacerCambios);

		//panel del centro
		JPanel panelCentro = new JPanel();

		euros = new JButton("A euros");
		dolares = new JButton("A dólares");
		desglosar = new JButton("Desglosar");

		euros.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 14));
		euros.setForeground(Color.BLUE);
		dolares.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 14));
		dolares.setForeground(Color.BLUE);
		desglosar.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 14));
		desglosar.setForeground(Color.BLUE);

		panelCentro.add(euros);
		panelCentro.add(dolares);
		panelCentro.add(desglosar);


		//panel sur
		textoAbajo = new JTextArea();
		JScrollPane panelSur = new JScrollPane(textoAbajo);
		panelSur.setPreferredSize(new Dimension(200,200));


		panelPrincipal.add(panelNorte, BorderLayout.NORTH);
		panelPrincipal.add(panelCentro, BorderLayout.CENTER);
		panelPrincipal.add(panelSur, BorderLayout.SOUTH);

		gcp.add(panelPrincipal);


		//añado los listener a mis botones
		euros.addActionListener(new ControlEventos());
		dolares.addActionListener(new ControlEventos());
		desglosar.addActionListener(new ControlEventos());


	}

	public static void main(String[] args) {
		Ejercicio02 ventana = new Ejercicio02();
		ventana.setLocationRelativeTo(null);
		ventana.pack();
		ventana.setVisible(true);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}


	class ControlEventos implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {

			Object item = e.getSource();

			try {
				 dineroAModificar = Double.parseDouble(monedaHacerCambios.getText());
				if (item == euros) {
					monedaHacerCambios.setText(""+ dineroAModificar / num);
				}
				if (item == dolares) {
					monedaHacerCambios.setText(""+  dineroAModificar * num);
				}if (item == desglosar) {
					metodoDesglosar(dineroAModificar);
				}
			} catch (NullPointerException e2) {
				JOptionPane.showMessageDialog(null, "No se puede dejar en nulo");
			}catch (NumberFormatException e2) {
				JOptionPane.showMessageDialog(null, "Necesita un número no una cadena de texto");
			}




		}

		/**
		 * Método para el desglose de las monedas
		 */
		private void metodoDesglosar(Double dinero) {
			textoAbajo.setText("");
			double [] array = {500,200,100,50,20,10,5,2,1,0.50,0.20,0.10,0.05,0.02,0.01};
			
			for (int i = 0; i < array.length; i++) {
				
				if ((dinero / array[i]) >= 0.99) {
					textoAbajo.append((int)( dinero / array[i]) + " de " + array[i] +"\n");
					dinero = dinero % array[i];
					System.out.println(dinero);
				}
				
			}
			
		}
		
	}
	
	
	

}
