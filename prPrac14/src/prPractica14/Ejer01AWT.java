package prPractica14;

import java.awt.*;

public class Ejer01AWT {

	public static void main(String[] args) {
		
		//Crear contenedor
		Frame f = new Frame("Mi primer GUI");
		
		//Seleccionar un gestor de esquemas
		f.setLayout(new FlowLayout());
		
		
		//Crear los componentes adecuados
		Button bSi = new Button("Si");
		Button bNo = new Button("No");
		Label lNombre = new Label("Nombre");
		
		
		//Agrerarlos al contenedor
		f.add(lNombre);
		f.add(bSi);
		f.add(bNo);
		
		//Dimensionar el contenedor (opcional)
		f.setSize(400,200);
		
		
		//Pedir ajuste de los componentes al contenedor
		f.pack();
		
		//Mostrar el contenedor
		f.setVisible(true);
		
		
		//Programar el evento de cierre de ventana
		f.addWindowListener(new ControlVentana());
		
	}

}
