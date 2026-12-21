package prEjercicios03;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ValidaDniNieCif extends JFrame{

	private JTextField fieldDni, fieldNie;
	private JLabel etiquetaDni, etiquetaNie;
	private JButton botonDni, botonNie;


	public ValidaDniNieCif() {
		Container gcp = getContentPane();

		JPanel panelPrincipal = new JPanel();
		panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));

		//panel del dni
		JPanel panelDni = new JPanel();
		fieldDni = new JTextField();
		fieldDni.setPreferredSize(new Dimension(150,40));

		etiquetaDni = new JLabel("Dni");
		botonDni = new JButton("Validar dni");
		botonDni.setPreferredSize(new Dimension(150,40));

		panelDni.add(etiquetaDni);
		panelDni.add(fieldDni);
		panelDni.add(botonDni);


		//panel del dni
		JPanel panelNie = new JPanel();
		fieldNie = new JTextField();
		fieldNie.setPreferredSize(new Dimension(150,40));

		etiquetaNie = new JLabel("Nie");
		botonNie = new JButton("Validar Nie");
		botonNie.setPreferredSize(new Dimension(150,40));

		panelNie.add(etiquetaNie);
		panelNie.add(fieldNie);
		panelNie.add(botonNie);


		panelPrincipal.add(panelDni);
		panelPrincipal.add(panelNie);
		gcp.add(panelPrincipal);

		//añado los eventos
		botonDni.addActionListener(new controlEventos());

	}

	public static void main(String[] args) {
		ValidaDniNieCif ventana = new ValidaDniNieCif();
		ventana.setLocationRelativeTo(null);
		ventana.pack();
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setVisible(true);
	}

	class controlEventos implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {

			if (e.getSource() == botonDni) {
				validaDni();
			}else if (e.getSource() == botonNie) {
				validaNie();
			}

		}

	}

	/**
	 * Método en el cual comprobamos:
	 * 1. Que tenga menor de 9 caracteres de longitud
	 * 2. Guardo en un string todas las letras que pueden tener los dnis para comprobarlo posteriormente
	 * 3. Hago un substring para sacar los numeros del dni para dividirlo entre 23 para comprobarlo con 
	 * las letras
	 * @return
	 */
	public void validaDni() {

		try {
			String dni = fieldDni.getText();
			if (dni.length()!=9) {
				throw new Exception();
			}

			String letras = "TRWAGMYFPDXBNJZSQVHLCKET";

			//Divido la cadena para poder hacer la division entre 23 y asi poder sacar la letra para validar
			String numerosDiv = dni.substring(0,8);
			int resto = Integer.parseInt(numerosDiv) % 23;

			if (letras.charAt(resto) == dni.charAt(8)) {
				botonDni.setBackground(Color.GREEN);
			}else {
				botonDni.setBackground(Color.RED);
			}

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Tienes que introducir 9 caracteres y si no es eso el formato"
					+ " del dni bien");
		}

	}

	/**
	 * Método que me valida los nie
	 */
	public void validaNie() {
		try {
			String nie = fieldNie.getText();
			String nuevoNie ="";
			switch (Character.toUpperCase(nie.charAt(0))) {
			case 'X': nuevoNie += "0";
				break;
			case 'Y': nuevoNie += "1";
				break;
			case 'Z': nuevoNie += "2";
			default:
				break;
			}
			
			nuevoNie += nie.substring(1);
			
		} catch (Exception e) {
			
		}
	}

}
