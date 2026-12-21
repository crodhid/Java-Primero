import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.*;

public class Ejercicio04 extends JFrame{

	public Ejercicio04(){

		Container gcp = getContentPane();

		JMenuBar barraMenu = new JMenuBar();

		//Hago los menus de arriba
		JMenu archivo = new JMenu("Archivo");
		JMenu edicion = new JMenu("Edicion");
		JMenu ayuda = new JMenu("Ayuda");
		JMenu ver = new JMenu("Ver");

		//Relleno el meno ver con las distintas opciones
		JMenuItem normal = new JMenuItem("Normal");
		JMenuItem diseño = new JMenuItem("Diseño de página");
		JMenuItem esquema = new JMenuItem("Esquema");
		JMenuItem mapa = new JMenuItem("Mapa del documento");
		JMenuItem zoom = new JMenuItem("Zoom");
		zoom.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, ActionEvent.CTRL_MASK));
		JMenu barraHerramientas = new JMenu("Barra de herramientas");

		JCheckBoxMenuItem formato = new JCheckBoxMenuItem("Formato");
		JCheckBoxMenuItem estandar = new JCheckBoxMenuItem("Estandar");
		JCheckBoxMenuItem dibujo = new JCheckBoxMenuItem("Dibujo");

		//relleno el menu dentro del mismo menu
		barraHerramientas.add(formato);
		barraHerramientas.add(estandar);
		barraHerramientas.add(dibujo);

		//ahora relleno el menu con los items y submenu
		ver.add(normal);
		ver.add(diseño);
		ver.add(esquema);
		ver.add(barraHerramientas);
		ver.add(mapa);
		ver.add(zoom);

		//lo añado a la barra principal
		barraMenu.add(archivo);
		barraMenu.add(edicion);
		barraMenu.add(ver);
		barraMenu.add(ayuda);


		//hago las cosas del panel de abajo
		String [] arrayComboBox = {"Courier New", "Times NewRoman", "Arial"};

		JComboBox comboBox = new JComboBox<>(arrayComboBox);

		JCheckBox negrita = new JCheckBox("Negrita");
		negrita.setBackground(Color.orange);
		JCheckBox cursiva = new JCheckBox("Cursiva");
		cursiva.setBackground(Color.orange);
		JCheckBox subrayado = new JCheckBox("Subrayado");
		subrayado.setBackground(Color.orange);

		JPanel panelSur = new JPanel();
		panelSur.add(comboBox);
		panelSur.add(negrita);
		panelSur.add(cursiva);
		panelSur.add(subrayado);
		panelSur.setBackground(Color.orange);

		//Le da formato y color a la letra
		negrita.setFont(new Font("Comic Sans MS", Font.BOLD|Font.ITALIC, 25) {
		});
		negrita.setForeground(Color.gray);

		gcp.setLayout(new FlowLayout());
		gcp.setBackground(Color.ORANGE);
		gcp.add(panelSur);

		//añado el menu
		setJMenuBar(barraMenu);
	}

	public static void main(String[] args) {
		Ejercicio04 ventana = new Ejercicio04();
		ventana.setLocationRelativeTo(null);
		ventana.pack();
		ventana.setVisible(true);
		ventana.setDefaultCloseOperation(EXIT_ON_CLOSE);    

	}
}
