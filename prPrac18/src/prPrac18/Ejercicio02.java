package prPrac18;

import javax.swing.*;
import javax.swing.border.TitledBorder;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejercicio02 extends JFrame{

	private JLabel lPuntos;
	private JTextField tfDadoPrimero, tfDadoSegundo, 
	tfDadoPrimeroRespuesta, tfDadoSegundoRespuesta;
	int cont;

	private JButton bLanzarDados;


	public Ejercicio02() {
		super("Jugar a los dados");
		Container gcp = getContentPane();
		this.setIconImage(new ImageIcon("Dados.gif").getImage());
		
		JPanel panelPrincipal = new JPanel(new BorderLayout());
		cont = 0;
		lPuntos = new JLabel("Puntos obtenidos: " + cont, JLabel.RIGHT);

		//hago todas las cosas de los tf de los dados
		tfDadoPrimero = new JTextField();
		tfDadoPrimero.setPreferredSize(new Dimension(100,40));
		tfDadoPrimero.setBorder(new TitledBorder("Dado 1"));
		tfDadoSegundo = new JTextField();
		tfDadoSegundo.setPreferredSize(new Dimension(100,40));
		tfDadoSegundo.setBorder(new TitledBorder("Dado 2"));

		tfDadoPrimeroRespuesta = new JTextField();
		tfDadoPrimeroRespuesta.setPreferredSize(new Dimension(100,40));
		tfDadoPrimeroRespuesta.setBorder(new TitledBorder("Dado 1"));

		tfDadoSegundoRespuesta = new JTextField();
		tfDadoSegundoRespuesta.setPreferredSize(new Dimension(100,40));
		tfDadoSegundoRespuesta.setBorder(new TitledBorder("Dado 2"));

		//Hago el panel del centro
		JPanel panelCentro = new JPanel();
		JPanel panelCentroIzquierda = new JPanel(new GridLayout(2,1));
		panelCentroIzquierda.add(tfDadoPrimero);
		panelCentroIzquierda.add(tfDadoSegundo);

		panelCentroIzquierda.setBorder(new TitledBorder("Apuesta Jugador"));

		JPanel panelCentroDerecha = new JPanel(new GridLayout(2,1));
		tfDadoPrimeroRespuesta.setEditable(false);
		tfDadoSegundoRespuesta.setEditable(false);
		tfDadoPrimeroRespuesta.setBackground(Color.WHITE);
		tfDadoSegundoRespuesta.setBackground(Color.WHITE);
		panelCentroDerecha.add(tfDadoPrimeroRespuesta);
		panelCentroDerecha.add(tfDadoSegundoRespuesta);
		panelCentroDerecha.setBorder(new TitledBorder("Resultado"));

		
		panelCentroIzquierda.setPreferredSize(new Dimension(150,100));
		panelCentroDerecha.setPreferredSize(new Dimension(150,100));
		panelCentro.add(panelCentroIzquierda);
		panelCentro.add(panelCentroDerecha);

		//panel sur
		JPanel panelSur = new JPanel();
		bLanzarDados = new JButton("Lanzar dados", new ImageIcon("dados-03.gif"));
		

		bLanzarDados.setPreferredSize(new Dimension(200,70));
		panelSur.add(bLanzarDados);
		//añado todo al panel
		panelPrincipal.add(lPuntos, BorderLayout.NORTH);
		panelPrincipal.add(panelCentro, BorderLayout.CENTER); 
		panelPrincipal.add(panelSur, BorderLayout.SOUTH); 

		gcp.add(panelPrincipal);

		//añado los listener
		bLanzarDados.addActionListener(new controlVentana());

	}

	public static void main(String[] args) {
		Ejercicio02 ventana = new Ejercicio02();
		ventana.setLocationRelativeTo(null);
		ventana.pack();
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setVisible(true);

	}


	class controlVentana implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {

			try {
				int numeroPrimero = Integer.valueOf(tfDadoPrimero.getText());
				int numeroSegundo = Integer.valueOf(tfDadoSegundo.getText());
				if (numeroPrimero < 1 || numeroPrimero >6 || numeroSegundo <1 || numeroSegundo > 6) {
					throw new NumberFormatException(); //lo lanzo yo a la excepcion de abajo
				}else {
					int numRandomPrimero = (int) (Math.random()*6+1);
					int numRandomSegundo = (int) (Math.random()*6+1);
					tfDadoPrimeroRespuesta.setText(String.valueOf(numRandomPrimero));
					tfDadoSegundoRespuesta.setText(String.valueOf(numRandomSegundo));
					
					if ((numeroPrimero == numRandomPrimero || numeroPrimero == numRandomSegundo) 
							&& (numeroSegundo == numRandomPrimero || numeroSegundo == numRandomSegundo)) {
						cont += 25;
					}else if (numeroPrimero == numRandomPrimero || numeroPrimero == numRandomSegundo) {
						cont+= 10;
					}else if (numeroSegundo == numRandomPrimero || numeroSegundo == numRandomSegundo) {
						cont+=10;
					}else {
						cont -= 5;
					}
					
					lPuntos.setForeground(Color.red);
					lPuntos.setText("Puntos obtenidos: " + cont);
				}


			} catch (NumberFormatException e2) {

				JOptionPane.showMessageDialog(null, "Debe introducir numeros entre 1 y 6");

			}


		}

	}

}
