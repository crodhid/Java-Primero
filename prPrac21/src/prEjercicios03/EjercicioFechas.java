package prEjercicios03;

import javax.swing.*;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Lo voy a hacer de forma de las listas desplegables
 */
public class EjercicioFechas extends JFrame{

	private JComboBox<String> dia, mes;
	private JLabel etiquetaDia, etiquetaMes, etiquetaAño;
	private JTextField fieldAño;
	private JTextArea areaResultado;
	private JButton botonValida;

	public EjercicioFechas() {
		Container gcp = getContentPane();

		JPanel panelPrincipal = new JPanel();
		panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));

		//panel de arriba
		JPanel panelArriba = new JPanel();
		panelArriba.add(preparaPanelArriba());

		//panel centro
		JPanel panelCentro = new JPanel();
		areaResultado = new JTextArea();
		areaResultado.setPreferredSize(new Dimension(100,50));
		JScrollPane panelScroll = new JScrollPane(areaResultado);
		panelCentro.add(panelScroll);


		//panel de abajo
		JPanel panelAbajo = new JPanel();
		botonValida = new JButton("Validar");
		botonValida.setPreferredSize(new Dimension(150,50));
		panelAbajo.add(botonValida);

		//añado todo al panel con boxlayout
		panelPrincipal.add(panelArriba);
		panelPrincipal.add(panelCentro);
		panelPrincipal.add(panelAbajo);

		gcp.add(panelPrincipal);

		//añado el listener al boton
		botonValida.addActionListener(new ControlVentana());

	}

	public static void main(String[] args) {
		EjercicioFechas ventana = new EjercicioFechas();
		ventana.setLocationRelativeTo(null);
		ventana.pack();
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setVisible(true);
	}



	private JPanel preparaPanelArriba() {
		etiquetaDia = new JLabel("Día");
		etiquetaMes = new JLabel("Mes");
		etiquetaAño = new JLabel("Año");

		String [] dias = new String [31];
		for (int i = 0; i < dias.length; i++) {
			dias[i] = String.valueOf(i+1);
		}

		dia = new JComboBox<String>(dias);

		String [] mesArray = new String[12];
		for (int i = 0; i < mesArray.length; i++) {
			mesArray[i] = String.valueOf(i+1);
		}
		
		mes = new JComboBox<String>(mesArray);

		fieldAño = new JTextField();
		fieldAño.setPreferredSize(new Dimension(50,25));

		JPanel panelArriba = new JPanel();
		panelArriba.add(etiquetaDia);
		panelArriba.add(dia);
		panelArriba.add(etiquetaMes);
		panelArriba.add(mes);
		panelArriba.add(etiquetaAño);
		panelArriba.add(fieldAño);
		return panelArriba;



	}

	class ControlVentana implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			
			String fecha = String.valueOf(dia.getSelectedItem()) +"/"+ String.valueOf(mes.getSelectedItem())+
					"/"+ fieldAño.getText();
			System.out.println(fecha);
			
			if (LibFechas8.isFechaCorrecta(fecha)) {
				areaResultado.setText("Fecha correcta");
			}else {
				areaResultado.setText("Fecha incorrecta");
			}
			
		}

	}


}




