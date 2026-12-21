import java.awt.*;
import javax.swing.*;

public class Ejercicio03 extends JFrame{
    
    public Ejercicio03(){
        this.setTitle("Mi calculadora");
        Container gcp = getContentPane();

        //Hago el panel principal que es un borderlayout, lo que meto en el constructor es el gap
        JPanel panelPrincipal = new JPanel(new BorderLayout(10,5));

        //Hago la parte del norte
        JPanel panelNorte = new JPanel(new FlowLayout());

        JLabel etiquetaResultado = new JLabel("Resultado");
        JTextField fieldNorte = new JTextField();

        fieldNorte.setPreferredSize(new Dimension(100,30));

        panelNorte.add(etiquetaResultado);
        panelNorte.add(fieldNorte);

        //Hago la parte del centro

        JPanel panelCentro = new JPanel(new GridLayout(4,4));

        JButton primero = new JButton("1");
        JButton segundo = new JButton("2");
        JButton tercero = new JButton("3");
        JButton cuarto = new JButton("4");
        JButton quinto = new JButton("5");
        JButton sexto = new JButton("6");
        JButton septimo = new JButton("7");
        JButton octavo = new JButton("8");
        JButton noveno = new JButton("9");
        JButton cero = new JButton("0");
        JButton suma = new JButton("+");
        JButton resta = new JButton("-");
        JButton multiplica = new JButton("*");
        JButton division = new JButton("/");
        JButton punto = new JButton(".");
        JButton igual = new JButton("=");

        panelCentro.add(primero);
        panelCentro.add(segundo);
        panelCentro.add(tercero);
        panelCentro.add(suma);
        panelCentro.add(cuarto);
        panelCentro.add(quinto);
        panelCentro.add(sexto);
        panelCentro.add(resta);
        panelCentro.add(septimo);
        panelCentro.add(octavo);
        panelCentro.add(noveno);
        panelCentro.add(multiplica);
        panelCentro.add(cero);
        panelCentro.add(punto);
        panelCentro.add(igual);
        panelCentro.add(division);


        //Hago el panel del sur
        JPanel panelSur = new JPanel();
        JRadioButton dec = new JRadioButton("Dec");
        JRadioButton  bin = new JRadioButton("Bin");
        JRadioButton hex = new JRadioButton("Hex");
        JRadioButton oct = new JRadioButton("Oct");
        panelSur.add(dec);
        panelSur.add(bin);
        panelSur.add(hex);
        panelSur.add(oct);

        //AÑADO TODO AL PANEL PRINCIPAL AÑADIENDO AL ESTE Y AL OESTE DOS PANELES VACIOS
        panelPrincipal.add(panelNorte, BorderLayout.NORTH);
        panelPrincipal.add(panelCentro, BorderLayout.CENTER);
        panelPrincipal.add(panelSur, BorderLayout.SOUTH);
        panelPrincipal.add(new JLabel(" "),BorderLayout.EAST);
        panelPrincipal.add(new JLabel(" "),BorderLayout.WEST);

        

        gcp.add(panelPrincipal);



    }

    public static void main(String[] args) {
        Ejercicio03 ventana = new Ejercicio03();
        ventana.setLocationRelativeTo(null);
        ventana.pack();
        ventana.setVisible(true);
        ventana.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
