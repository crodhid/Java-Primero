package prPrac20;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.List;

public class Ejercicio02 extends JFrame{

	private JCheckBox diesel, asientos, tapiceria, llantas, pintura;
	private JComboBox<String> numLlantas;
	private JList<String> colores;
	private JLabel informacion;
	
	public Ejercicio02() {
		Container gcp = getContentPane();
		
		JPanel panelPrincipal = new JPanel();
		
		//PANEL GESTOR DEL MISMO SWING
		panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
		
		//hago el primer panel de arriba 
		JPanel panelPrimero = new JPanel(new GridLayout(5,1));
		diesel = new JCheckBox("Diesel");
		asientos = new JCheckBox("Asientos deportivos");
		tapiceria = new JCheckBox("Tapicería de cuero");
		llantas = new JCheckBox("Llantas de aleación");
		pintura = new JCheckBox("Pintura metalizada");
		
		//pongo el de pintura por default seleccionado
		pintura.setSelected(true);;
		
		panelPrimero.add(diesel);
		panelPrimero.add(asientos);
		panelPrimero.add(tapiceria);
		panelPrimero.add(llantas);
		panelPrimero.add(pintura);
		
		
		panelPrimero.setBorder(new TitledBorder("Elija extras"));
		
		//hago el segundo panel
		JPanel panelSegundo = new JPanel();
		
		String [] arrayComboBox = {"Tres radios", "Cinco radios", " Siete radios", "Nueve radios"};
		numLlantas = new JComboBox<String>(arrayComboBox);
		numLlantas.setEnabled(false);
		
		panelSegundo.add(numLlantas);
		
		panelSegundo.setBorder(new TitledBorder("Elija número de llantas"));
		
		//hago el tercer panel
		
		String [] arrayList = {"Rojo", "Verde", "Azul", "Negro"};	
		colores = new JList<String>(arrayList);
		
		
		JScrollPane panelTercero = new JScrollPane(colores);
		panelTercero.setBorder(new TitledBorder("Elija color"));
		
		
		
		//Hago el cuarto panel
		JPanel panelCuarto = new JPanel();
		informacion = new JLabel("Información");
		informacion.setForeground(Color.BLUE);
		
		panelCuarto.add(informacion);
		panelCuarto.setBorder(new TitledBorder("Acciones realizadas"));
		
		panelPrincipal.add(panelPrimero);
		panelPrincipal.add(panelSegundo);
		panelPrincipal.add(panelTercero);
		panelPrincipal.add(panelCuarto);
		
		panelPrincipal.setBorder(new EmptyBorder(20,10,20,10));
		
		gcp.add(panelPrincipal);
		
		
		//añado los listener
		llantas.addItemListener(new ControlEventos());
		pintura.addItemListener(new ControlEventos());
		asientos.addItemListener(new ControlEventos());
		numLlantas.addItemListener(new ControlEventos());
		colores.addListSelectionListener(new ControlEventos());
		
		
	}
	
	public static void main(String[] args) {
		Ejercicio02 ventana = new Ejercicio02();
		ventana.setLocationRelativeTo(null);
		ventana.pack();
		ventana.setVisible(true);
	}
	
	class ControlEventos implements ItemListener, ListSelectionListener {

	    @Override
	    public void valueChanged(ListSelectionEvent e) {
	        
	            String colorSeleccionado = colores.getSelectedValue();
	            
	            if (colorSeleccionado.equalsIgnoreCase("Rojo")) {
					informacion.setForeground(Color.red);
				}else if (colorSeleccionado.equalsIgnoreCase("Verde")) {
					informacion.setForeground(Color.green);
				}else if (colorSeleccionado.equalsIgnoreCase("Azul")) {
					informacion.setForeground(Color.blue);
				}else if (colorSeleccionado.equalsIgnoreCase("negro")) {
					informacion.setForeground(Color.black);
				}
                informacion.setText("Color elegido: " + colorSeleccionado);
	        
	    }

	    @Override
	    public void itemStateChanged(ItemEvent e) {

	        Object src = e.getSource();
	        
	        if (src == llantas) {
	            numLlantas.setEnabled(llantas.isSelected());
	        }

	        if (src == pintura) {
	            colores.setEnabled(pintura.isSelected());
	        }

	        if (src == asientos) {
	            tapiceria.setSelected(true);
	            tapiceria.setEnabled(false);
	        }
	        
	        if (src == numLlantas) {
				JComboBox<String> opcion = (JComboBox<String>) e.getSource();
				informacion.setText("Número de llantas sacado: " + opcion.getSelectedItem());
			}
	        
	    }
	}
	
}
