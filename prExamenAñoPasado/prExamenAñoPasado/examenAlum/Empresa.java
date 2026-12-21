
import java.util.SortedSet;

public class Empresa {
    private SortedSet<Empleado> empleadosEmpresa;

    public Empresa(SortedSet<Empleado> empleadosEmpresa) {
        this.empleadosEmpresa = empleadosEmpresa;
    }

    public SortedSet<Empleado> getEmpleadosEmpresa() {
        return empleadosEmpresa;
    }

    public void setEmpleadosEmpresa(SortedSet<Empleado> empleadosEmpresa) {
        this.empleadosEmpresa = empleadosEmpresa;
    }

    
    //Método para poder añadir empleados
    public boolean añadeEmpleado(Empleado empl){
        return empleadosEmpresa.add(empl);
    }

    //Método para buscar empleados

    public Empleado buscarEmpleado(Empleado emp){
        Empleado resultado = null;
    }



    @Override
    public String toString(){
        String cad = "EMPLEADOS DE LA EMPRESA";
        for (Empleado empleado : empleadosEmpresa) {
            cad += "\n\t" + empleado.toStringLineal();
        }
        return cad;
    }


    /**
     * /**
     * Método que se encarga de convertir los Empleados en EmpleadosTiempoCompleto
     */
//    public void convierteEmpleadosTiempoCompleto() {
//
//        // Lista temporal para almacenar los empleados a convertir
//        List<Empleado> empleadosConvertidos = new ArrayList<>();
//
//        // Recorrer el conjunto original sin modificarlo directamente
//        for (Empleado emp : empleados) {
//        // Ojo, que esta condición no nos vale, ya que es la superclase, y siempre devolverá true
//        // if (emp instanceof Empleado)
//       
//            if (!(emp instanceof EmpleadoTiempoCompleto) &&
//            !(emp instanceof EmpleadoPorHoras)) { // Verificar que sea un objeto Empleado
//           
//                empleadosConvertidos.add(
//                new EmpleadoTiempoCompleto(emp.getNombre(), emp.getNumHijos(),
//                                  emp.getCatProfesional(), emp.getFechaNac(), 0));
//            }
//        }
//       
//        // Borrar los empleados de la colección original
//        for (Empleado emp: empleadosConvertidos) {
//        this.borrar(emp);
//        }
//       
//        // Agregar los empleados convertidos
//        empleados.addAll(empleadosConvertidos);
//       
//        /*
//         * Así no podemos hacerlo, ya que no se puede modificar y borrar al mismo tiempo la colección
//           for (Empleado emp: this.empleados) {
//   
//if (!(emp instanceof EmpleadoTiempoCompleto) &&
//            !(emp instanceof EmpleadoPorHoras))  // Verificar que sea un objeto Empleado
//           
//this.empleados.remove(emp);
//this.agregarEmpleado(new EmpleadoTiempoCompleto(emp.getNombre(), emp.getNumHijos(),
//                                       emp.getCatProfesional(), emp.getFechaNac(), 0));

*/
     */
    }

}
