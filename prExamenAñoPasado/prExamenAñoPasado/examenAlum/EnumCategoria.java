package examenAlum;

public enum EnumCategoria {
	
	PROGRAMADOR_JUNIOR(1500), 
	PROGRAMADOR_SENIOR(1600) ,
	JEFE_DE_EQUIPO(2500),
	ANALISTA(2500),
	JEFE_DE_PROYECTO(3000);

	//Hago la variable final para poder acceder a la descripcion
    private final int sueldoCategoria;

    //Constructor de esta clase para poder tener la descripcion
    private EnumCategoria(int sueldoCategoria) {
        this.sueldoCategoria = sueldoCategoria;
    }

    //Get para obtener la descripcion
    public int getSueldoCategoria(){
        return sueldoCategoria;
    }



}
