package prPrac11;
public class Vivienda extends Propiedades{
    //Hago las variables de instancia propias de esta clase
    private TipoVivienda tipoVivienda;
    private int numBaños, numDormitorios;

    public Vivienda(int numBaños, int numDormitorios, TipoVivienda tipoVivienda, String codigoProp, String descripcionSobrePropiedad, String direccion, double metrosCuadrados, double precio) {
        super(codigoProp, descripcionSobrePropiedad, direccion, metrosCuadrados, precio, TipoPropiedad.VIVIENDA);
        this.numBaños = numBaños;
        this.numDormitorios = numDormitorios;
        this.tipoVivienda = tipoVivienda;
    }

    public TipoVivienda getTipoVivienda() {
        return tipoVivienda;
    }

    public void setTipoVivienda(TipoVivienda tipoVivienda) {
        this.tipoVivienda = tipoVivienda;
    }

    public int getNumBaños() {
        return numBaños;
    }

    public void setNumBaños(int numBaños) {
        this.numBaños = numBaños;
    }

    public int getNumDormitorios() {
        return numDormitorios;
    }

    public void setNumDormitorios(int numDormitorios) {
        this.numDormitorios = numDormitorios;
    }

    @Override
    public double beneficio(){
        return super.beneficio() + (super.getPrecio() *0.25);
    }

    @Override
    public String toString() {
        return super.toString() +
        		"\n\tTipo de vivienda: " + tipoVivienda +
        		"\n\tNúmero de baños: " + numBaños +
        		"\n\tNúmero de dormitorios: " + numDormitorios;
    }


    
}
