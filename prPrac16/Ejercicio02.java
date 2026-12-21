
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.*;

public class Ejercicio02 extends JFrame{
    
    public Ejercicio02(){

        Container gcp = this.getContentPane();

        //Creo la barra de menus
        JMenuBar menuBarra = new JMenuBar();

        //Creo los menus 
        JMenu primerMenu = new JMenu("Entrada 1");
        JMenu segundoMenu = new JMenu("Entrada 2");
        JMenu tercerMenu = new JMenu("Ayuda");


        //Creo los componentes del primer menu
        JMenuItem subEntrada1= new JMenuItem("SubEntrada 1.1.");
        JMenuItem subEntrada2= new JMenuItem("SubEntrada 1.2.");

        //Le añado el acelerador a la de ctrl + e;
        subEntrada2.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E, ActionEvent.CTRL_MASK));

        //Creo el submenu y sus componentes
        JMenu submenu3 = new JMenu("SubEntrada 1.3.");
        JMenuItem subMenuItem1 = new JMenuItem("SubEntrada 1.3.1.");
        JCheckBoxMenuItem subMenuItem2 = new JCheckBoxMenuItem("SubEntrada 1.3.2.");
        submenu3.add(subMenuItem1);
        submenu3.add(subMenuItem2);

        //añado todo al menu 1
        primerMenu.add(subEntrada1);
        primerMenu.add(subEntrada2);
        primerMenu.add(submenu3);

        //Añado los distintos menus a la barra
        menuBarra.add(primerMenu);
        menuBarra.add(segundoMenu);
        menuBarra.add(tercerMenu);

        //Lo añado al contenedor
        this.setJMenuBar(menuBarra);


    }

    public static void main(String[] args) {
        Ejercicio02 ventana = new Ejercicio02();
        ventana.setLocationRelativeTo(null);
        ventana.pack();
        ventana.setVisible(true);
        ventana.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
