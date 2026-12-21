import java.awt.*;
import javax.swing.*;

public class Ejercicio01 extends JFrame{
    
    public Ejercicio01(){
        Container gcp = this.getContentPane();

        // Botones
        JButton primero = new JButton("Primero");
        JButton segundo = new JButton("Segundo");
        JButton tercero = new JButton("Tercero");
        JButton cuarto = new JButton("Cuarto");
        JButton quinto = new JButton("Quinto");
        JButton sexto = new JButton("Sexto");
        JButton septimo = new JButton("Septimo");
        JButton octavo = new JButton("Octavo");
        JButton noveno = new JButton("Noveno");

        // Panel donde irán los botones
        JPanel panel = new JPanel(new GridLayout(4,2));

        panel.add(primero);
        panel.add(segundo);
        panel.add(tercero);
        panel.add(cuarto);
        panel.add(quinto);
        panel.add(sexto);
        panel.add(septimo);
        panel.add(octavo);
        panel.add(noveno);

        // ScrollPane que contiene el panel
        JScrollPane panelBotones = new JScrollPane(panel);
        panelBotones.setPreferredSize(new Dimension(130,110));

        gcp.setLayout(new FlowLayout());
        gcp.add(panelBotones);
    }

    public static void main(String[] args) {
        Ejercicio01 ventana = new Ejercicio01();
        ventana.setLocationRelativeTo(null);
        ventana.pack();
        ventana.setVisible(true);
    }
}