package Calculadora;

import java.awt.Color;
import java.awt.event.*;
import java.util.Arrays;
import java.util.List;

import javax.swing.JButton;
import javax.swing.UIManager;

public class Controlador implements ActionListener, KeyListener, FocusListener {

	/**
	 * Variables de instancia
	 */
	private Vista miVista ; //Vista
	private ProcesaDatos pd; //Modelo

	/**
	 * Constructor al que le llega mi vista
	 * @param v
	 */
	public Controlador(Vista v) {
		miVista = v;
		pd = new ProcesaDatos(miVista.getTfRdo());
	}

	/**
	 * Método de focus listener (ganar o perder el foco en un botón)
	 */

	@Override
	public void focusGained(FocusEvent e) {
		e.getComponent().setBackground(Color.LIGHT_GRAY);
	}

	@Override
	public void focusLost(FocusEvent e) {
		JButton botonPulsado = (JButton) e.getSource();

		//		//Primer planteamiento preguntando por el texto del boton
		//		if (botonPulsado.getText().equals(" + ") || botonPulsado.getText().equals(" - ") 
		//				|| botonPulsado.getText().equals(" * ") 
		//				|| botonPulsado.getText().equals(" / ") 
		//				|| botonPulsado.getText().equals(".") 
		//				|| botonPulsado.getText().equals("=") ) {
		//			e.getComponent().setBackground(UIManager.getColor("Button.setBackground"));
		//		}else {
		//			e.getComponent().setBackground(Color.cyan);
		//		}
		//
		//		//Segundo planteamiento preguntando por el alias del boton
		//		if (botonPulsado.getActionCommand().equals("+") || botonPulsado.getActionCommand().equals("-") 
		//				|| botonPulsado.getActionCommand().equals("*") 
		//				|| botonPulsado.getActionCommand().equals("/") 
		//				|| botonPulsado.getActionCommand().equals(".") 
		//				|| botonPulsado.getActionCommand().equals("=") ) {
		//			e.getComponent().setBackground(UIManager.getColor("Button.setBackground"));
		//		}else {
		//			e.getComponent().setBackground(Color.cyan);
		//		}

		//tercer planteamiento preguntando directamente por el componente
		//Convierto el array en una lista y le hago el contains del e.getsource

		//		if (Arrays.asList(miVista.getbOperadores()).contains(e.getSource())|| 
		//				e.getSource() == miVista.getbPunto() 
		//				|| e.getSource() == miVista.getbIgual()) {
		//			e.getComponent().setBackground(UIManager.getColor("Button.setBackground"));
		//		}else {
		//			e.getComponent().setBackground(Color.cyan);
		//		}


		//Cuarto planteamiento convirtiendo el texto del boton a numero
		//si salta excepcino sabemos que no es numero
		//		try {
		//			
		//			Integer.parseInt(botonPulsado.getText());
		//			
		//			e.getComponent().setBackground(Color.cyan);
		//			
		//		} catch (NumberFormatException e2) {
		//			System.out.println("Excepcion");
		//			e.getComponent().setBackground(UIManager.getColor("Button.setBackground"));
		//		}

		//Quinto planteamiento usando expresiones regulares
		if (botonPulsado.getText().matches("[0-9]")) {
			e.getComponent().setBackground(Color.CYAN);
		}else {
			e.getComponent().setBackground(null);
		}

	}


	/**
	 * Métodos de keylistener (pulsar un botón tecleando su valor en el teclado)
	 */
	@Override
	public void keyTyped(KeyEvent e) {

		//Primero obtenemos el valor de la tecla pulsada
		char valorTeclaPulsada = e.getKeyChar();

		//Definimos una variable jbutton para cada vez que tecleen un numero le demos foco a los botones de la pantalla
		//Si no coincide la tecla con ningun boton esta variable estara a null
		JButton botonPulsado = null;
		
		
		
		
		try {
			botonPulsado = asignaFoco(valorTeclaPulsada);
			
			if (botonPulsado != null) {
				pd.procesa(valorTeclaPulsada);
			}
		} catch (MiExcepcion e1) {
			e.getComponent().setBackground(Color.red);
			miVista.getTfRdo().setText(e1.getMessage());
		}

	}


	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub

	}


	/**
	 * Método de actionlistener (pulsar un boton con el raton)
	 */

	@Override
	public void actionPerformed(ActionEvent e) {

		//Obtener una referencia al boton que se ha pulsado
		JButton botonPulsado = (JButton) e.getSource();

		//Como al metodo tiene que llegarle un valor char le pasamos el charat(0) del string
		char valorBotonPulsado = botonPulsado.getActionCommand().charAt(0);

		try {
			pd.procesa(valorBotonPulsado);
		} catch (MiExcepcion e1) {
			botonPulsado.setBackground(Color.RED);
			miVista.getTfRdo().setText(e1.getMessage());
		}

	}

	private JButton asignaFoco(char valorTeclaPulsada) {
		
		/**
		 * PRIMERA FORMA CON CASE
		 */
		
//		JButton botonPulsado = switch (valorTeclaPulsada) {
//		case '+' -> miVista.getbOperadores()[0];
//		case '-' -> miVista.getbOperadores()[1];
//		case '*' -> miVista.getbOperadores()[2];
//		case '/' -> miVista.getbOperadores()[3];
//		case '.' -> miVista.getbPunto();
//		case '=' -> miVista.getbIgual();
//		case '0','1','2','3','4','5','6','7','8','9'
//		-> miVista.getbDigitos()[valorTeclaPulsada - 48];
//		default -> null;
//		};
//		
//		if (botonPulsado != null) {
//			botonPulsado.requestFocus();
//		}
//		
//		return botonPulsado;
		
		/**
		 * SEGUNDA FORMA CON LISTAS Y ARRAYS
		 */
		
		List<JButton> listaBotones = Arrays.asList(miVista.getbDigitos());
		listaBotones.addAll(Arrays.asList(miVista.getbOperadores()));
		
		Jbutton botonPulsado = listaBotones.get(listaBotones.indexOf(listaBotones))
		
	}
	
}
