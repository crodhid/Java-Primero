package examenAlum;

public enum EnumPlus {
	
	ACTIVIDAD(50),
	ASISTENCIA(30),
	FLEXIBILIDAD(60), 
	BENEFICIOS_EXTRAS(100),
	FORMACION(80),
	RESIDENCIA(200),
	TRABAJO_FIN_DE_SEMANA(250),
	NOCTURNIDAD(100);
	

	 //Hago la variable final para poder acceder a la descripcion
    private final int plus;

    //Constructor de esta clase para poder tener la descripcion
    private EnumPlus(int plus) {
        this.plus = plus;
    }

    //Get para obtener la descripcion
    public int getPlus(  ){
        return plus;
    }
}
