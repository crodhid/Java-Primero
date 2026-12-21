package Ejercicio11;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;

public class Controlador implements ActionListener {

    /**
     * Variables de instancia en el cual mi ruta la tengo aqui para poder acceder desde los distintos métodos al igual que el mapa
     */
    private Vista miVista;
    private Map<String, String> diccionario = new HashMap<>();
    private Path ruta;

    public Controlador(Vista v) {
        miVista = v;
        cargarDiccionario();
    }

    /**
     * Método propio para cargar el diccionario dependiendo de la opción que elija al principio en el optionpane
     * 1. Si elige de español a ingles == 0
     * 2. Inglés a español == 1
     * 
     * Abro un flujo de lectura en el cual lo spliteo por la coma metiendolo en un array y esto metiendolo dentro un mapa
     * con el trim el cual me quita espacios en blanco al principio y al final para evitar problemas
     */
    private void cargarDiccionario() {

        if (miVista.getRespuestaPregunta() == 0) {
            ruta = Path.of("src/Ejercicio11/DiccionarioEspañolaIngles.txt");
        } else {
            ruta = Path.of("src/Ejercicio11/DiccionarioInglesaEspañol.txt");
        }

        try (BufferedReader lectura = new BufferedReader(new FileReader(ruta.toFile()))) {
            String linea;
            while ((linea = lectura.readLine()) != null) {
                String[] partes = linea.split(" , ");
                if (partes.length == 2) {
                    diccionario.put(partes[0].trim(), partes[1].trim());
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar el fichero: " + e.getMessage());
        }
    }

    /**
     * Programo mi controlador para que primero compruebo que no esta vacío el field de la palabra a traducir para que no de error
     * Después si mi palabra la tengo registrada en el segundo field directamente aparece la traducción y si no
     * le pregunto si quiere guardar la traducción de la palabra 
     * si dice que si le digo que me diga la palabra hago un salto de linea y la guardo con el mismo formato
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String palabra = miVista.getFieldPrimero().getText().trim();

        if (palabra.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Escribe una palabra para traducir");
            return;
        }

        if (diccionario.containsKey(palabra)) {
            miVista.getFieldSegundo().setText(diccionario.get(palabra));
        } else {
            int respuestaAñadir = JOptionPane.showConfirmDialog(null, "Esa palabra no la tenemos en el diccionario, ¿Desea añadirla?","Pregunta para añadir palabra", JOptionPane.YES_NO_OPTION);


            if (respuestaAñadir == 0) {

                String palabraAñadir = JOptionPane.showInputDialog("Dime la traducción de la palabra: " + miVista.getFieldPrimero().getText());

                try (BufferedWriter escritura = new BufferedWriter(new FileWriter(ruta.toFile(),true))) {
                    escritura.newLine();
                    escritura.write(miVista.getFieldPrimero().getText() + " , " + palabraAñadir);
                    diccionario.put(miVista.getFieldPrimero().getText(), palabraAñadir);

                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }

        }
    }

   
}