
public class Ejercicio02 {

	// ------------------------------------------------
	// Crear un diálogo asociado a esta ventana (Frame)
	// ------------------------------------------------
	JDialog d = new JDialog(this,"Título de diálogo",false);
	 // this es el JFrame, he heredado de JFrame
	d.setLayout(new FlowLayout());
	d.add(new JLabel("Esto es una ventana de diálogo"));
	d.add(new JButton("OK"));
	d.pack();
	d.setSize(200, 90);
	d.setResizable(false);
	d.setVisible(true);
	d.setLocationRelativeTo(this);
	//d.setLocation(200,200);
	// Controlar el cierre del diálogo, OJO, se oculta, no se sale de la aplicación
	d.setDefaultCloseOperation(HIDE_ON_CLOSE);

}
