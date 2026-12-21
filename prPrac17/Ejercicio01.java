import java.awt.*;
import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

public class Ejercicio01 extends JFrame{

    public Ejercicio01(){

        Container gcp = getContentPane();

        JPanel principal = new JPanel(new BorderLayout());
        principal.setBorder(new EmptyBorder(10,30,10,30));

        // Parte norte
        JLabel etiqueta = new JLabel("Esto es un ejercicio de Java", SwingConstants.CENTER);

        

        // Parte centro
        JPanel centro = new JPanel(new GridLayout(1,3,10,10));

        // Centro izquierda
        JPanel centroIzq = new JPanel(new GridLayout(3,1,5,5));
        JButton primero = new JButton("Botón 1");
        JButton segundo = new JButton("Botón 2");
        JButton tercero = new JButton("Botón 3");

        centroIzq.add(primero);
        centroIzq.add(segundo);
        centroIzq.add(tercero);

        // Centro medio (lista con scroll)
        String [] listaString = new String[10];

        for (int cont = 0; cont < listaString.length; cont++) {
            listaString[cont] = "Item número: " + (cont + 1);
        }

        JList<String> listaArray = new JList<>(listaString);
        JScrollPane panelCentroCentro = new JScrollPane(listaArray);

        // Centro derecha
        JPanel panelCentroDerecha = new JPanel(new GridLayout(4,1));
        JLabel marca = new JLabel("Marca tu edad");
        JRadioButton menorVeinte = new JRadioButton("Menor de 20");
        JRadioButton mayorVeinte = new JRadioButton("Mayor de 20 y menor de 35");
        JRadioButton mayorTodo = new JRadioButton("Mayor de 35 años");

        //le añado el borde
        panelCentroDerecha.setBorder(
        new CompoundBorder(
        new TitledBorder("Borde compuesto"),
        new BevelBorder(BevelBorder.RAISED)));

        panelCentroDerecha.add(marca);
        panelCentroDerecha.add(menorVeinte);
        panelCentroDerecha.add(mayorVeinte);
        panelCentroDerecha.add(mayorTodo);

        // Añadir al centro
        centro.add(centroIzq);
        centro.add(panelCentroCentro);
        centro.add(panelCentroDerecha);

        // Parte sur
        JPanel panelSur = new JPanel();

        String [] arrayCombo = {"Eleccion 1", "Eleccion 2", "Eleccion 3"};
        JComboBox<String> comboBox = new JComboBox<>(arrayCombo);

        JLabel observacion = new JLabel("Observación:");
        JTextField campoTexto = new JTextField();
        campoTexto.setPreferredSize(new Dimension(150,20));

        panelSur.add(comboBox);
        panelSur.add(observacion);
        panelSur.add(campoTexto);
        

        // Añadir todo al panel principal
        principal.add(etiqueta, BorderLayout.NORTH);
        principal.add(centro, BorderLayout.CENTER);
        principal.add(panelSur, BorderLayout.SOUTH);

        // Añadir panel principal al frame
        gcp.add(principal);
    }

    public static void main(String[] args) {

        Ejercicio01 ventana = new Ejercicio01();
        ventana.setLocationRelativeTo(null);
        ventana.pack();
        ventana.setVisible(true);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
}