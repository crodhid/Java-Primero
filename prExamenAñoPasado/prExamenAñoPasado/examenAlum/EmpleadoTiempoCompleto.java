
import examenAlum.EnumCategoria;
import examenAlum.EnumPlus;
import java.util.List;

public class EmpleadoTiempoCompleto  extends Empleado{
    private int trienios;
    List<EnumPlus> listaPluses;

    public EmpleadoTiempoCompleto(List<EnumPlus> listaPluses, int trienios, EnumCategoria categoriaProfesional, String fechaNacimiento, String nombre, int numHijos) {
        super(categoriaProfesional, fechaNacimiento, nombre, numHijos);
        this.listaPluses = listaPluses;
        this.trienios = trienios;
    }

    //GETTERS AND SETTERS
    public int getTrienios() {
        return trienios;
    }

    public void setTrienios(int trienios) {
        this.trienios = trienios;
    }

    public List<EnumPlus> getListaPluses() {
        return listaPluses;
    }

    public void setListaPluses(List<EnumPlus> listaPluses) {
        this.listaPluses = listaPluses;
    }


    //Método que permite añadir un plus cuando se quiera
    public boolean añadePlus(EnumPlus plus){
        return listaPluses.add(plus);
    }


    /**
     * Método que cálcula el salario bruto redefinido
     */
     @Override
     public double salarioBruto(){
        double total = super.salarioBruto() + (100 * trienios);

        if (!listaPluses.isEmpty()) {
            for (EnumPlus elem : listaPluses) {
                total += elem.getPlus();
            }
        }
        return total;
     }


     @Override
     public String toString (){
        return super.toString() +
        "\n\tEmpleado a tiempo completo" +
        "\n\tNúmero de trienios: " + trienios + 
        "\n\tPlus:" + listaPluses.toString();
     }

}
