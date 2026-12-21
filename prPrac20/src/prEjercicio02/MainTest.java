package prEjercicio02;

import javax.swing.JFrame;

public class MainTest {

	public static void main(String[] args) {

		//Creo un objeto vista
		Vista miVista = new Vista();
		
		//Creo un objeto controlador
		Controlador ctr = new Controlador(miVista);
		
		
		//llamo al metodo que añade los listener a los objetos
		miVista.control(ctr);
		
		//Creo el objeto ventana
		JFrame ventana = new JFrame("Eventos tipo check, combo y lista");
		
		//Colocar sobre el contenedor la vista
		ventana.setContentPane(miVista);
		
		//añadimos el cierre y eso
		ventana.pack();
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setVisible(true);
		
	}

}
