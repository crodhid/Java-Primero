package  Ejercicio11;

import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Vista extends JPanel{
    
    private int respuestaPregunta;
    private JTextField fieldPrimero, fieldSegundo;
    private JButton bTraducir;
    private JLabel lTraducir, lTraducido;
    
    
    public Vista(){

        JPanel panelPrincipal = new JPanel();
        
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));

        //Hago mi dialogo para que elija cual quiere
        respuestaPregunta = JOptionPane.showConfirmDialog(null, "Dale al boton de Yes si quieres traducir de Español a Inglés, si quieres de Inglés a Español dale a que no ", "Ventana elección", JOptionPane.YES_NO_OPTION);

        System.out.println(respuestaPregunta);

        //meto el segundo panel con los botones (esto no lo hago en método porque no ocupa nada)
        JPanel panelBoton = new JPanel();
        panelBoton.setLayout(new FlowLayout(FlowLayout.CENTER));

        bTraducir = new JButton("Traducir");

        panelBoton.add(bTraducir);

        panelPrincipal.add(preparaPanelArriba());
        panelPrincipal.add(panelBoton);
        

        add(panelPrincipal);


       


    }


    private JPanel preparaPanelArriba(){

        //Inicializo los textfield y les doy un tamaño en concreto metiendolos dentro de un panel
        JPanel panelArriba = new JPanel();

        fieldPrimero = new JTextField();
        fieldPrimero.setPreferredSize(new Dimension(80,35));
        fieldSegundo = new JTextField();
        fieldSegundo.setPreferredSize(new Dimension(80,35));

        fieldSegundo.setEditable(false);
        
        lTraducir = new JLabel("Palabra a traducir: ");
        lTraducido = new JLabel("Traducción: ");

        panelArriba.add(lTraducir);
        panelArriba.add(fieldPrimero);
        panelArriba.add(lTraducido);
        panelArriba.add(fieldSegundo);
        return panelArriba;

    }


    //método para añadir los listener
    public void control(Controlador ctr){

        bTraducir.addActionListener(ctr);


    }



    //todos los getters y los setters

    public int getRespuestaPregunta() {
        return respuestaPregunta;
    }

    public void setRespuestaPregunta(int respuestaPregunta) {
        this.respuestaPregunta = respuestaPregunta;
    }

    public JTextField getFieldPrimero() {
        return fieldPrimero;
    }

    public void setFieldPrimero(JTextField fieldPrimero) {
        this.fieldPrimero = fieldPrimero;
    }

    public JTextField getFieldSegundo() {
        return fieldSegundo;
    }

    public void setFieldSegundo(JTextField fieldSegundo) {
        this.fieldSegundo = fieldSegundo;
    }

    public JButton getbTraducir() {
        return bTraducir;
    }

    public void setbTraducir(JButton bTraducir) {
        this.bTraducir = bTraducir;
    }

    public JLabel getlTraducir() {
        return lTraducir;
    }

    public void setlTraducir(JLabel lTraducir) {
        this.lTraducir = lTraducir;
    }

    public JLabel getlTraducido() {
        return lTraducido;
    }

    public void setlTraducido(JLabel lTraducido) {
        this.lTraducido = lTraducido;
    }


}
