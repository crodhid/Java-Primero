package prPrac11;
public enum TipoPropiedad {

    LOCAL("Local comercial"), 
    APARCAMIENTO("Plaza de aparcamiento"), 
    VIVIENDA("Vivienda"), 
    FINCA("Finca rústica"),
    SOLAR("Solar");

    //Hago la variable final para poder acceder a la descripcion
    private final String descripcion;

    //Constructor de esta clase para poder tener la descripcion
    private TipoPropiedad(String descripcion) {
        this.descripcion = descripcion;
    }

    //Get para obtener la descripcion
    public String getDescripcion(  ){
        return descripcion;
    }

}
