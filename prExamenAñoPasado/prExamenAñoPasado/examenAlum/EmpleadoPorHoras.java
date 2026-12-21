
import examenAlum.EnumCategoria;

public class EmpleadoPorHoras extends Empleado {
    private int numHorasTrabajadas;

    public EmpleadoPorHoras(int numHorasTrabajadas, EnumCategoria categoriaProfesional, String fechaNacimiento, String nombre, int numHijos) {
        super(categoriaProfesional, fechaNacimiento, nombre, numHijos);
        this.numHorasTrabajadas = numHorasTrabajadas;
    }

    //Getters and setters
    public int getNumHorasTrabajadas() {
        return numHorasTrabajadas;
    }

    public void setNumHorasTrabajadas(int numHorasTrabajadas) {
        this.numHorasTrabajadas = numHorasTrabajadas;
    }

    @Override
    public double salarioBruto(){
        double total = super.salarioBruto() / 150;
        return total * numHorasTrabajadas;
    }
    

    @Override
    public String toString(){
        return super.toString() + 
        "\n\tEmpleado por horas: " + numHorasTrabajadas + " horas trabajadas";
    }

    
}
