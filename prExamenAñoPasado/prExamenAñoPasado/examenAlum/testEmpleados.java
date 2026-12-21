
import examenAlum.EnumCategoria;
import examenAlum.EnumPlus;
import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

public class testEmpleados {
    public static void main(String[] args) {
        Empleado e1 = new Empleado(EnumCategoria.PROGRAMADOR_JUNIOR, "29/04/1997", "Pepe García", 0);
        System.out.println(e1);


        //Prueba empleado a tiempo completo
        List<EnumPlus> listaPluses = new ArrayList<>();
        listaPluses.add(EnumPlus.BENEFICIOS_EXTRAS);
        listaPluses.add(EnumPlus.FORMACION);
        EmpleadoTiempoCompleto e2 = new EmpleadoTiempoCompleto(listaPluses, 3, EnumCategoria.JEFE_DE_EQUIPO, "18/09/1985", "María Ríos", 3);

        System.out.println(e2);


        //Prueba de empleado por horas
        EmpleadoPorHoras e3 = new EmpleadoPorHoras(120, EnumCategoria.PROGRAMADOR_JUNIOR, "16/10/1995", "Martín Luque", 1);
        System.out.println(e3);


        //Creo una empresa y los meto todos dentro de esta
        
        SortedSet<Empleado> empleadosEmpresa = new TreeSet<>();
        empleadosEmpresa.add(e1);
        empleadosEmpresa.add(e2);
        empleadosEmpresa.add(e3);

        Empresa emp1 = new Empresa(empleadosEmpresa);
        System.out.println(emp1);


    }

    

}
