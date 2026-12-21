package prPrac18;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejemplo02 extends JFrame{
	
	private JButton aceptar, cancelar;
	private JTextField textoNombre;
	private JPasswordField textoContraseña;
	private JLabel usuario, contraseña, introduzca;
	
	public Ejemplo02() {
		Container gcp = getContentPane();
		
		JPanel panelPrincipal = new JPanel(new BorderLayout());
		JPanel panelCentro = new JPanel(new GridLayout(2,3,5,5));
		aceptar = new JButton("Aceptar");
		cancelar = new JButton("Cancelar");
		usuario = new JLabel("Usuario", JLabel.RIGHT);
		contraseña = new JLabel("Password", JLabel.RIGHT);
		introduzca = new JLabel("Introduzca usuario y clave", JLabel.CENTER);
		textoContraseña = new JPasswordField(8);		
		textoNombre = new JTextField(8);	
		
		panelCentro.add(usuario);
		panelCentro.add(textoNombre);
		panelCentro.add(aceptar);
		
		panelCentro.add(contraseña);
		panelCentro.add(textoContraseña);
		panelCentro.add(cancelar);
		
		panelPrincipal.add(panelCentro, BorderLayout.CENTER);
		panelPrincipal.add(introduzca, BorderLayout.SOUTH);
		
		panelPrincipal.setBorder(new EmptyBorder(20,10,20,10));
		
		gcp.add(panelPrincipal);
		
		//añado los listener
		aceptar.addActionListener(new controlEventos());
		cancelar.addActionListener(new controlEventos());
	}
	
	public static void main(String[] args) {
		Ejemplo02 ventana = new Ejemplo02();
		ventana.pack();
		ventana.setVisible(true);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	class controlEventos implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource() == aceptar) {
				//Como el getpassword me devuelve un array de caracteres lo convierto a string
				String contraseña = new String(textoContraseña.getPassword());

				if (textoNombre.getText().equalsIgnoreCase("cristian") 
				        && contraseña.equals("crack")) {
					introduzca.setForeground(Color.black);
					introduzca.setText("Datos correctos");
				    
				} else {
					introduzca.setForeground(Color.red);
					introduzca.setText("Datos incorrectos");
				}
			}else {
				introduzca.setForeground(Color.darkGray);
				introduzca.setText("Introduzca usuario y clave");
				textoNombre.setText("");
				textoContraseña.setText("");
			}
			
		}
		
	}
}
