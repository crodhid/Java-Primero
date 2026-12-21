package Controlador;

import Modelo.*;
import Vista.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.imageio.stream.MemoryCacheImageInputStream;
import javax.swing.JOptionPane;

public class Controlador implements ActionListener, ItemListener {

    //Variables de instancia
    Vista miVista;
    Inmobiliaria inm;

    //Hago el constructor 
    public Controlador(Vista v) {
        this.miVista = v;
        inm = new Inmobiliaria();
    }

    //Metodos de la interfaz itemlistener
    @Override
    public void itemStateChanged(ItemEvent e) {
        if (miVista.getComboPropiedad().getSelectedItem() == TipoPropiedad.VIVIENDA) {
            estadoVivienda(true);
            estadoFinca(false);
        } else if (miVista.getComboPropiedad().getSelectedItem() == TipoPropiedad.FINCA) {
            estadoFinca(true);
            estadoVivienda(false);
        } else {
            estadoFinca(false);
            estadoVivienda(false);
        }

    }

    //Método de la interfaz actionlistener
    @Override
    public void actionPerformed(ActionEvent e) {
    	
    	
        if (e.getSource() == miVista.getGuardar()) {
            guardar();

        } else if (e.getSource() == miVista.getLimpiar()) {
            limpiaDefault();
        } else if (e.getSource() == miVista.getConsultar()) {
        	consultar();
        }else {
			borraPropiedad();
		}

    }

    /**
     * Método que va habilitano la vivienda, le llega el estado depende de cual este seleccionado en el combobox
     * @param estado
     */
    private void estadoVivienda(Boolean estado) {
        miVista.getComboTipoVivienda().setEnabled(estado);
        miVista.getNumBaños().setEnabled(estado);
        miVista.getNumDormitorios().setEnabled(estado);
    }

    /**
     * Método que va habilitando el panel de la finca, le llega el estado para saber si esta 
     * seleccionado en el combo o no
     * @param estado
     */
    private void estadoFinca(Boolean estado) {
        miVista.getComboTerreno().setEnabled(estado);
        miVista.getElecSi().setEnabled(estado);
        miVista.getElecNo().setEnabled(estado);
        miVista.getAguaSi().setEnabled(estado);
        miVista.getAguaNo().setEnabled(estado);
        miVista.getVivSi().setEnabled(estado);
        miVista.getVivNo().setEnabled(estado);
    }

    /**
     * Método que establece toda mi interfaz como estaba al principio por default
     */
    private void limpiaDefault() {
        miVista.getFieldCodigo().setText(" ");
        miVista.getComboPropiedad().setSelectedIndex(3);;
        miVista.getFieldPrecio().setText("0");
        miVista.getFieldSuperficie().setText("0");
        miVista.getFieldDireccion().setText(" ");
        miVista.getAreaDescripcion().setText(" ");
		miVista.getFieldCodigo().setEditable(true);
		miVista.getGuardar().setText("Guardar");
		miVista.getComboTipoVivienda().setSelectedIndex(0);
		miVista.getNumDormitorios().setSelectedIndex(0);
		miVista.getNumBaños().setSelectedIndex(0);
		miVista.getComboTerreno().setSelectedIndex(0);
		miVista.getAguaSi().setSelected(true);
		miVista.getElecSi().setSelected(true);
		miVista.getVivSi().setSelected(true);
    }

    /**
     * Método para el boton de guardar en el que controlo:
     * 1. Excepciones para saber si donde codigo estan poniendo un string o si el codigo ya existe
     * 2. Si el boton es de guardar cambios para que borre la propiedad y posteriormente volver a añadirla
     * 3. Guardar en las distintas propiedades sabiendo que tengo fincas y viviendas y propiedades, todas con herencia
     * 4. Los joptionpane que muestran los toString casteando la propiedad dependiendo del que seleccione
     */
    private void guardar() {
    	try {
			int codigo = Integer.parseInt(miVista.getFieldCodigo().getText());
    	
			if (inm.buscar(codigo)!=null) {
				throw new Exception();
			}
			
			
    	Propiedades prop;
    	
    	if (miVista.getGuardar().getText().equalsIgnoreCase("Guardar cambios")) {
			inm.borraPropiedadCodigo(codigo);
			miVista.getGuardar().setText("Guardar");
		}
    	
            if (miVista.getComboPropiedad().getSelectedItem() == TipoPropiedad.FINCA) {
            	//se puede hacer tanto con los if como con el is selected, ya que devuelve un booleano
            	//si no esta seleccionado devuelve false ya
                boolean agua = miVista.getAguaSi().isSelected()
                , electricidad, vivienda;
               

                if (miVista.getElecSi().isSelected()) {
                    electricidad = true;
                } else {
                    electricidad = false;
                }

                if (miVista.getVivSi().isSelected()) {
                    vivienda = true;
                } else {
                    vivienda = false;
                }
               
                //PARA CUANDO EL COMBO TIENE FINCAS RUSTICAS SELECCIONADO
                prop = new FincasRusticas(
                        agua,
                        electricidad,
                        TipoTerreno.valueOf(miVista.getComboTerreno().getSelectedItem().toString()),
                        vivienda,
                        miVista.getFieldCodigo().getText(),
                        miVista.getAreaDescripcion().getText(),
                        miVista.getFieldDireccion().getText(),
                        Double.parseDouble(miVista.getFieldSuperficie().getText()),
                        Double.parseDouble(miVista.getFieldPrecio().getText()));
                inm.añade(prop);
                //Hago el optionpane
                JOptionPane.showMessageDialog(miVista, prop.toString());

                //PARA CUANDO EL COMBO TIENE DE PROPIEDAD SELECCIONADO VIVIENDA
            } else if (miVista.getComboPropiedad().getSelectedItem() == TipoPropiedad.VIVIENDA) {
            	prop = new Vivienda(
                        (Integer) miVista.getNumBaños().getSelectedItem(), //como es integer el combo simplemente se le castea lo seleccionado
                        (Integer) miVista.getNumDormitorios().getSelectedItem(),
                        //esto se hace para sacar el valor del combo de vivienda
                        TipoVivienda.valueOf(miVista.getComboTipoVivienda().getSelectedItem().toString()),
                        miVista.getFieldCodigo().getText(),
                        miVista.getAreaDescripcion().getText(),
                        miVista.getFieldDireccion().getText(),
                        Double.parseDouble(miVista.getFieldSuperficie().getText()),
                        Double.parseDouble(miVista.getFieldPrecio().getText()));
                inm.añade(prop);

                JOptionPane.showMessageDialog(null, prop.toString());

                //AÑADIR CUALQUIER PROPIEDAD
            } else {
            	prop = new Propiedades(miVista.getFieldCodigo().getText(), miVista.getAreaDescripcion().getText(), miVista.getFieldDireccion().getText(),
                        Double.parseDouble(miVista.getFieldSuperficie().getText()), Double.parseDouble(miVista.getFieldPrecio().getText()),
                        TipoPropiedad.valueOf(miVista.getComboPropiedad().getSelectedItem().toString()));
                inm.añade(prop);
                
                
                //Joptionpane para cualquier propiedad
                JOptionPane.showMessageDialog(null, prop.toString());
            }
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "No se puede poner un string en numerico", "Error", JOptionPane.ERROR_MESSAGE);
		}catch (Exception e) {
			JOptionPane.showMessageDialog(null, "No se admiten codigos repetidos", "Código repetido", JOptionPane.ERROR_MESSAGE);
		}
    	
    }
    
    /**
     * Método para consultar las propiedades guardadas en el que controlo:
     * 1. Excepciones para saber si mi lista con las propiedades esta vacía, tambien para saber si hay punteros nulos
     * 2. Un JoptionPane guardado en una variable selección con la cual con el método de buscar la propiedad en mi
     * inmobiliaria la busco y asi puedo consultarla
     * 3. Todo controlado para saber que mostrar y habilitar paneles sea finca propiedades o vivienda
     */
    private void consultar() {
    	try {
			miVista.getGuardar().setText("Guardar cambios");
            Object[] arrayNumCodigo = new Object[inm.getListaPropiedades().size()];

            int cont = 0;
            for (Propiedades p : inm.getListaPropiedades()) {
                arrayNumCodigo[cont] = p.getCodigoProp();
                cont++;
            }

            Object seleccion = JOptionPane.showInputDialog(
                    null,
                    "Elige la propiedad a consultar",
                    "Propiedades disponibles",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    arrayNumCodigo,
                    arrayNumCodigo[0]
            );

            //relleno los datos dependiendo de la seleccion que hizo
			//me creo un objeto de tipo propiedad con esa seleccion
			Propiedades prop = inm.buscar(Integer.parseInt(seleccion.toString()));
			
			//ahora relleno todo con los datos de la prop buscada
			miVista.getFieldCodigo().setText(prop.getCodigoProp());
			miVista.getFieldCodigo().setEditable(false);
			miVista.getComboPropiedad().setSelectedIndex(prop.getTipoProp().ordinal());
			miVista.getFieldPrecio().setText("" + prop.getPrecio());
			miVista.getFieldSuperficie().setText("" + prop.getMetrosCuadrados());
			miVista.getFieldDireccion().setText(prop.getDireccion());
			miVista.getAreaDescripcion().setText(prop.getDescripcionSobrePropiedad());

			if (prop.getTipoProp() == TipoPropiedad.FINCA) {
				//Le hago un casting para poder acceder a los propios metodos de fincarustica
				FincasRusticas finca = (FincasRusticas) prop;
				
				miVista.getComboTerreno().setSelectedItem(TipoTerreno.valueOf(finca.getTipoTerreno().toString()));
				
				if (finca.isAgua()) {
					miVista.getAguaSi().setSelected(true);
				}else {
					miVista.getAguaNo().setSelected(true);
				}
				
				if (finca.isLuz()) {
					miVista.getElecSi().setSelected(true);
				}else {
					miVista.getElecNo().setSelected(true);
				}
				
				if (finca.isVivienda()) {
					miVista.getVivSi().setSelected(true);
				}else {
					miVista.getVivNo().setSelected(true);
				}
				
						
				}
			
        } catch (IndexOutOfBoundsException e2) {
            JOptionPane.showMessageDialog(null, "No hay ninguna propiedad dentro de la inmobiliaria" );
            
        }catch(NullPointerException e3){
			JOptionPane.showMessageDialog(null, "Nulo detectado");
		}
    }
    
    /**
     * Método para borrar la propiedad una vez consultada por el código en la que controlo:
     * 1. Si el codigo es válido o no
     * 2. un joptionpane para que me diga si o no, el cual me devuelve un int y lo guardo en una variable
     * 3. un if para confirmar si quiere borrarla o no con dos joptionpane para confirmarlo todo
     */
    private void borraPropiedad() {
    	try {
			
    		int codigo =Integer.parseInt(miVista.getFieldCodigo().getText());
    		
    		//El orden es interfaz donde se muestra, mensaje, titulo, y los botones de si y no
    		int respuesta = JOptionPane.showConfirmDialog(null, "¿Estás seguro que quieres borrar la propiedad?", 
    				"Borrado de propiedades", JOptionPane.YES_NO_OPTION);
    		if (respuesta == JOptionPane.YES_OPTION) {
				 inm.borraPropiedadCodigo(codigo);
				 JOptionPane.showMessageDialog(null, "La propiedad ha sido borrada");
			}else {
				 JOptionPane.showMessageDialog(null, "Operación de borrado cancelada");
			}
    		
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "No se puede poner un string en numerico", "Error", JOptionPane.ERROR_MESSAGE);
		}
    }
    
}
