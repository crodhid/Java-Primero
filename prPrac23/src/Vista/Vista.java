package Vista;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import Controlador.Controlador;
import Modelo.TipoPropiedad;
import Modelo.TipoTerreno;
import Modelo.TipoVivienda;

public class Vista extends JPanel {

    /**
	 * 
	 */
	private static final long serialVersionUID = -6582182880409413242L;
	// Labels
    private JLabel codigo, tipPropiedad, precio, superficie, direccion, descripcion;
    private JLabel tipoViviendaLabel, dormitoriosLabel, banosLabel;
    private JLabel tipoTerrenoLabel, suministroElectricoLabel, suministroAguaLabel, disponeViviendaLabel;

    // Fields
    private JTextField fieldCodigo, fieldPrecio, fieldSuperficie, fieldDireccion;
    private JTextArea areaDescripcion;

    // Combos
    private JComboBox<TipoPropiedad> comboPropiedad;
    private JComboBox<TipoVivienda> comboTipoVivienda;
    private JComboBox<TipoTerreno> comboTerreno;
    private JComboBox<Integer> numDormitorios, numBaños;

    // Radios
    private JRadioButton elecSi, elecNo, aguaSi, aguaNo, vivSi, vivNo;

    // Botones
    private JButton guardar, consultar, borrar, limpiar;

    //Jscrollpane
    private JScrollPane scroll ;

    public Vista() {

        setLayout(new BorderLayout());

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));

        panelPrincipal.add(preparaPanelDatosGenerales());
        panelPrincipal.add(preparaPanelVivienda());
        panelPrincipal.add(preparaPanelFinca());
        panelPrincipal.add(preparaPanelBotones());

        panelPrincipal.setBorder(new EmptyBorder(10,10,10,10));

        add(panelPrincipal, BorderLayout.CENTER);
    }
    
    //Método para añadir los listener
    public void control(Controlador ctr) {
    	comboPropiedad.addItemListener(ctr);
    	guardar.addActionListener(ctr);
    	borrar.addActionListener(ctr);
    	consultar.addActionListener(ctr);
    	limpiar.addActionListener(ctr);
    }
    

    // ================= DATOS GENERALES =================
    private JPanel preparaPanelDatosGenerales() {

        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new TitledBorder("Datos generales"));

        //Primer panel 
        JPanel fila1 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        codigo = new JLabel("Código:");
        fieldCodigo = new JTextField();
        fieldCodigo.setPreferredSize(new Dimension(40,20));
        

        tipPropiedad = new JLabel("Tipo propiedad:");
        comboPropiedad = new JComboBox<>(TipoPropiedad.values());

        //Método para poner un indice que yo quiera, en este caso pongo el de la finca
        comboPropiedad.setSelectedIndex(3);
        
        precio = new JLabel("Precio:");
        fieldPrecio = new JTextField();
        fieldPrecio.setPreferredSize(new Dimension(60,20));
        fieldPrecio.setText("0");
        fieldPrecio.setHorizontalAlignment(SwingConstants.RIGHT);
        
        superficie = new JLabel("Superficie:");
        fieldSuperficie = new JTextField();
        fieldSuperficie.setPreferredSize(new Dimension(40,20));
        fieldSuperficie.setText("0");
        fieldSuperficie.setHorizontalAlignment(SwingConstants.RIGHT);
        fila1.add(codigo);
        fila1.add(fieldCodigo);
        fila1.add(tipPropiedad);
        fila1.add(comboPropiedad);
        fila1.add(precio);
        fila1.add(fieldPrecio);
        fila1.add(superficie);
        fila1.add(fieldSuperficie);

        panel.add(fila1);
        //Segundo panel
        JPanel fila2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        direccion = new JLabel("Dirección:");
        fieldDireccion = new JTextField();
        fieldDireccion.setPreferredSize(new Dimension(300,20));

        fila2.add(direccion);
        fila2.add(fieldDireccion);

        panel.add(fila2);

        //tercer panel
        JPanel fila3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        descripcion = new JLabel("Descripción:");
        areaDescripcion = new JTextArea(3,20);
        scroll = new JScrollPane(areaDescripcion);

        fila3.add(descripcion);
        fila3.add(scroll);

        panel.add(fila3);
    
       

        return panel;
    }

    // ================= VIVIENDA =================
    private JPanel preparaPanelVivienda() {

        JPanel panel = new JPanel(new GridLayout(1,6,5,5));
        panel.setBorder(new TitledBorder("Datos específicos para vivienda"));

        tipoViviendaLabel = new JLabel("Tipo vivienda:");
        comboTipoVivienda = new JComboBox<>(TipoVivienda.values());
        

        comboTipoVivienda.setEnabled(false);

        Integer[] arrayNum = {1,2,3,4,5,6,7};

        dormitoriosLabel = new JLabel("Dormitorios:");
        numDormitorios = new JComboBox<>(arrayNum);
        numDormitorios.setEnabled(false);

        banosLabel = new JLabel("Baños:");
        numBaños = new JComboBox<>(arrayNum);
        numBaños.setEnabled(false);

        panel.add(tipoViviendaLabel);
        panel.add(comboTipoVivienda);
        panel.add(dormitoriosLabel);
        panel.add(numDormitorios);
        panel.add(banosLabel);
        panel.add(numBaños);

        return panel;
    }

    // ================= FINCA =================
    private JPanel preparaPanelFinca() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new TitledBorder("Datos específicos para fincas rústicas"));

        tipoTerrenoLabel = new JLabel("Tipo terreno:");
        comboTerreno = new JComboBox<>(TipoTerreno.values());

        suministroElectricoLabel = new JLabel("Suministro eléctrico:");
        suministroAguaLabel = new JLabel("Suministro agua:");
        disponeViviendaLabel = new JLabel("Dispone de vivienda:");

        //panel tipo terreno
        JPanel panelTerreno = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTerreno.add(tipoTerrenoLabel);
        panelTerreno.add(comboTerreno);
        panel.add(panelTerreno);

        //panel de electrico
        //los meto dentro de una agrupacion para que asi no puedan activar los dos
        ButtonGroup grupoElec = new ButtonGroup();
        elecSi = new JRadioButton("Si");
        elecSi.setSelected(true);
        elecNo = new JRadioButton("No");

        grupoElec.add(elecSi);
        grupoElec.add(elecNo);
        
        JPanel panelElectrico = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelElectrico.add(suministroElectricoLabel);
        panelElectrico.add(elecSi);
        panelElectrico.add(elecNo);

        panel.add(panelElectrico);
        
        //panel de agua
        ButtonGroup grupoAgua = new ButtonGroup();
        aguaSi = new JRadioButton("Si");
        aguaSi.setSelected(true);
        aguaNo = new JRadioButton("No");

        grupoAgua.add(aguaSi);
        grupoAgua.add(aguaNo);
        
        JPanel panelAgua = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelAgua.add(suministroAguaLabel);
        panelAgua.add(aguaSi);
        panelAgua.add(aguaNo);

        panel.add(panelAgua);

        //panel dispone vivienda
        ButtonGroup grupoVivienda = new ButtonGroup();
        vivSi = new JRadioButton("Si");
        vivSi.setSelected(true);
        vivNo = new JRadioButton("No");

        grupoVivienda.add(vivSi);
        grupoVivienda.add(vivNo);
        
        JPanel panelVivienda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelVivienda.add(disponeViviendaLabel);
        panelVivienda.add(vivSi);
        panelVivienda.add(vivNo);

        panel.add(panelVivienda);

        return panel;
    }

   

   
    // ================= BOTONES =================
    private JPanel preparaPanelBotones() {

        JPanel panel = new JPanel(new FlowLayout());
        panel.setBorder(new TitledBorder("Operaciones disponibles sobre propiedades"));
        guardar = new JButton("Guardar");
        consultar = new JButton("Consultar");
        borrar = new JButton("Borrar");
        limpiar = new JButton("Limpiar");
        guardar.setPreferredSize(new Dimension(150,30));
        consultar.setPreferredSize(new Dimension(150,30));
        borrar.setPreferredSize(new Dimension(150,30));
        limpiar.setPreferredSize(new Dimension(150,30));

        panel.add(guardar);
        panel.add(consultar);
        panel.add(borrar);
        panel.add(limpiar);

        return panel;
    }

    
    //GETTERS AND SETTERS
    
	public JLabel getCodigo() {
		return codigo;
	}

	public void setCodigo(JLabel codigo) {
		this.codigo = codigo;
	}

	public JLabel getTipPropiedad() {
		return tipPropiedad;
	}

	public void setTipPropiedad(JLabel tipPropiedad) {
		this.tipPropiedad = tipPropiedad;
	}

	public JLabel getPrecio() {
		return precio;
	}

	public void setPrecio(JLabel precio) {
		this.precio = precio;
	}

	public JLabel getSuperficie() {
		return superficie;
	}

	public void setSuperficie(JLabel superficie) {
		this.superficie = superficie;
	}

	public JLabel getDireccion() {
		return direccion;
	}

	public void setDireccion(JLabel direccion) {
		this.direccion = direccion;
	}

	public JLabel getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(JLabel descripcion) {
		this.descripcion = descripcion;
	}

	public JLabel getTipoViviendaLabel() {
		return tipoViviendaLabel;
	}

	public void setTipoViviendaLabel(JLabel tipoViviendaLabel) {
		this.tipoViviendaLabel = tipoViviendaLabel;
	}

	public JLabel getDormitoriosLabel() {
		return dormitoriosLabel;
	}

	public void setDormitoriosLabel(JLabel dormitoriosLabel) {
		this.dormitoriosLabel = dormitoriosLabel;
	}

	public JLabel getBanosLabel() {
		return banosLabel;
	}

	public void setBanosLabel(JLabel banosLabel) {
		this.banosLabel = banosLabel;
	}

	public JLabel getTipoTerrenoLabel() {
		return tipoTerrenoLabel;
	}

	public void setTipoTerrenoLabel(JLabel tipoTerrenoLabel) {
		this.tipoTerrenoLabel = tipoTerrenoLabel;
	}

	public JLabel getSuministroElectricoLabel() {
		return suministroElectricoLabel;
	}

	public void setSuministroElectricoLabel(JLabel suministroElectricoLabel) {
		this.suministroElectricoLabel = suministroElectricoLabel;
	}

	public JLabel getSuministroAguaLabel() {
		return suministroAguaLabel;
	}

	public void setSuministroAguaLabel(JLabel suministroAguaLabel) {
		this.suministroAguaLabel = suministroAguaLabel;
	}

	public JLabel getDisponeViviendaLabel() {
		return disponeViviendaLabel;
	}

	public void setDisponeViviendaLabel(JLabel disponeViviendaLabel) {
		this.disponeViviendaLabel = disponeViviendaLabel;
	}

	public JTextField getFieldCodigo() {
		return fieldCodigo;
	}

	public void setFieldCodigo(JTextField fieldCodigo) {
		this.fieldCodigo = fieldCodigo;
	}

	public JTextField getFieldPrecio() {
		return fieldPrecio;
	}

	public void setFieldPrecio(JTextField fieldPrecio) {
		this.fieldPrecio = fieldPrecio;
	}

	public JTextField getFieldSuperficie() {
		return fieldSuperficie;
	}

	public void setFieldSuperficie(JTextField fieldSuperficie) {
		this.fieldSuperficie = fieldSuperficie;
	}

	public JTextField getFieldDireccion() {
		return fieldDireccion;
	}

	public void setFieldDireccion(JTextField fieldDireccion) {
		this.fieldDireccion = fieldDireccion;
	}

	public JTextArea getAreaDescripcion() {
		return areaDescripcion;
	}

	public void setAreaDescripcion(JTextArea areaDescripcion) {
		this.areaDescripcion = areaDescripcion;
	}

	public JComboBox<TipoPropiedad> getComboPropiedad() {
		return comboPropiedad;
	}

	public void setComboPropiedad(JComboBox<TipoPropiedad> comboPropiedad) {
		this.comboPropiedad = comboPropiedad;
	}

	public JComboBox<TipoVivienda> getComboTipoVivienda() {
		return comboTipoVivienda;
	}

	public void setComboTipoVivienda(JComboBox<TipoVivienda> comboTipoVivienda) {
		this.comboTipoVivienda = comboTipoVivienda;
	}

	public JComboBox<TipoTerreno> getComboTerreno() {
		return comboTerreno;
	}

	public void setComboTerreno(JComboBox<TipoTerreno> comboTerreno) {
		this.comboTerreno = comboTerreno;
	}

	public JComboBox<Integer> getNumDormitorios() {
		return numDormitorios;
	}

	public void setNumDormitorios(JComboBox<Integer> numDormitorios) {
		this.numDormitorios = numDormitorios;
	}

	public JComboBox<Integer> getNumBaños() {
		return numBaños;
	}

	public void setNumBaños(JComboBox<Integer> numBaños) {
		this.numBaños = numBaños;
	}

	public JRadioButton getElecSi() {
		return elecSi;
	}

	public void setElecSi(JRadioButton elecSi) {
		this.elecSi = elecSi;
	}

	public JRadioButton getElecNo() {
		return elecNo;
	}

	public void setElecNo(JRadioButton elecNo) {
		this.elecNo = elecNo;
	}

	public JRadioButton getAguaSi() {
		return aguaSi;
	}

	public void setAguaSi(JRadioButton aguaSi) {
		this.aguaSi = aguaSi;
	}

	public JRadioButton getAguaNo() {
		return aguaNo;
	}

	public void setAguaNo(JRadioButton aguaNo) {
		this.aguaNo = aguaNo;
	}

	public JRadioButton getVivSi() {
		return vivSi;
	}

	public void setVivSi(JRadioButton vivSi) {
		this.vivSi = vivSi;
	}

	public JRadioButton getVivNo() {
		return vivNo;
	}

	public void setVivNo(JRadioButton vivNo) {
		this.vivNo = vivNo;
	}

	public JButton getGuardar() {
		return guardar;
	}

	public void setGuardar(JButton guardar) {
		this.guardar = guardar;
	}

	public JButton getConsultar() {
		return consultar;
	}

	public void setConsultar(JButton consultar) {
		this.consultar = consultar;
	}

	public JButton getBorrar() {
		return borrar;
	}

	public void setBorrar(JButton borrar) {
		this.borrar = borrar;
	}

	public JButton getLimpiar() {
		return limpiar;
	}

	public void setLimpiar(JButton limpiar) {
		this.limpiar = limpiar;
	}

	public JScrollPane getScroll() {
		return scroll;
	}

	public void setScroll(JScrollPane scroll) {
		this.scroll = scroll;
	}
    
    
    
    
 
    
    
}