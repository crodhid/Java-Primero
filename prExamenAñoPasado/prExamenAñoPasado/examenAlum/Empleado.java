
import examenAlum.EnumCategoria;
import java.time.LocalDate;
import prPrac13.LibreriaFechasJava8;

public class Empleado implements Comparable<Empleado>{

    private final int IRPF = 4;


    private String nombre;
    private LocalDate fechaNacimiento;
    private EnumCategoria categoriaProfesional;
    private int numHijos;

    public Empleado(EnumCategoria categoriaProfesional, String fechaNacimiento, String nombre, int numHijos) {
        this.categoriaProfesional = categoriaProfesional;
        this.fechaNacimiento = LibreriaFechasJava8.convierteStringToLocalDate(fechaNacimiento);
        this.nombre = nombre;
        this.numHijos = numHijos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public EnumCategoria getCategoriaProfesional() {
        return categoriaProfesional;
    }

    public void setCategoriaProfesional(EnumCategoria categoriaProfesional) {
        this.categoriaProfesional = categoriaProfesional;
    }

    public int getNumHijos() {
        return numHijos;
    }

    public void setNumHijos(int numHijos) {
        this.numHijos = numHijos;
    }


    public double salarioBruto(){
        double total = categoriaProfesional.getSueldoCategoria();

        if (numHijos != 0) {
            total += numHijos *50;
        }

        return total;
    }

    public double salarioNeto(){
        double total = salarioBruto();
        //Aplico el 4% del irpf tambien en los siguientes calculos
        if (total < 1500) {
            total = total *0.91;
        }else if (total <2500) {
            total = total *0.86;
        }else if (total<3500) {
            total = total *0.81;
        }else{
            total = total *0.76;
        }
        return total;
    }


    @Override
    public String toString(){
        return nombre + " - Categoria: " + categoriaProfesional +
        "\n\tFecha de nacimiento: " + LibreriaFechasJava8.getFechaShort(fechaNacimiento) + "(" + LibreriaFechasJava8.getEdad(fechaNacimiento) +")"+
        "\n\tSalario bruto: " + salarioBruto() +
        "\n\tSalario Neto: " + salarioNeto() +
        "\n\tHijos: " + numHijos;
    }

    @Override
    public int compareTo(Empleado o) {
        int comparar = LibreriaFechasJava8.getEdad(this.fechaNacimiento) - LibreriaFechasJava8.getEdad(o.getFechaNacimiento());
        if (comparar != 0) {
            return comparar;
        }

        return this.nombre.compareToIgnoreCase(o.nombre);

    }

    public String toStringLineal(){
        return this.fechaNacimiento + " " + nombre + " (Salario neto: " + salarioNeto() +"€) - " + getClass().getSimpleName() ;
    }

}
