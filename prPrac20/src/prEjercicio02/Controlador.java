package prEjercicio02;

import java.awt.Color;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.JCheckBox;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class Controlador implements ItemListener, ListSelectionListener{

	//variable de instancia
	private Vista miVista ;
	
	/**
	 * Constructor
	 */
	public Controlador(Vista v) {
		miVista = v;
	}
	
	/**
	 * Método de listselectionlistener para el jlist
	 */
	@Override
	public void valueChanged(ListSelectionEvent e) {
		miVista.getEtiqueta().setForeground(
				miVista.getMapaColores().get(
						miVista.getListaColores().getSelectedValue()));
	
		miVista.getEtiqueta().setText("Color pintura: " + miVista.getListaColores().getSelectedValue());
	}

	/**
	 * Método de itemlistener para eventos de jcombobox y jcheckbox
	 */
	@Override
	public void itemStateChanged(ItemEvent e) {
		miVista.getEtiqueta().setForeground(Color.blue);
		
		// Comprobar si el componente que seha activado es el JComboBox
		if (e.getSource() == miVista.getCbRadios()) {
			miVista.getEtiqueta().setText("Número de radios: " + miVista.getCbRadios().getSelectedItem());
			return;
		}
		
		// Si continuamos en esta línea de código, es porque se ha marcado/desmarcado
		// uno de los check
		
		// Guardar en variables locales el texto del check y su estado
		String textoCheck = ((JCheckBox)e.getSource()).getText();
		int estadoCheck = e.getStateChange();  // SELECTED o DESELECTED
		
		// Mostrar en la etiqueta el texto del check activado
		miVista.getEtiqueta().setText(textoCheck);
		
		// ---------------------------------------------------
		// Programar los check de Llantas, Pintura y Asientos
		// Primer planteamiento
		if (e.getSource() == miVista.getChLlantas()) {
			if (estadoCheck == ItemEvent.SELECTED) 
				miVista.getCbRadios().setEnabled(true);
			else
				miVista.getCbRadios().setEnabled(false);
		}
		else if (e.getSource() == miVista.getChPintura()) {
			if (estadoCheck == ItemEvent.SELECTED)
				miVista.getSpLista().setVisible(true);
			else
				miVista.getSpLista().setVisible(false);
		}
		else if (e.getSource() == miVista.getChAsientos()) {
			if (estadoCheck == ItemEvent.SELECTED) {
				miVista.getChTapiceria().setSelected(true);
				miVista.getChTapiceria().setEnabled(false);
			}
			else {
				miVista.getChTapiceria().setSelected(false);
				miVista.getChTapiceria().setEnabled(true);				}
		}
	}

}
