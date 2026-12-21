package prPrac11;
public class FincasRusticas extends Propiedades{
    
    private TipoTerreno tipoTerreno;
    private boolean luz, agua, vivienda;

    public FincasRusticas(boolean agua, boolean luz, TipoTerreno tipoTerreno, boolean vivienda, String codigoProp, String descripcionSobrePropiedad, String direccion, double metrosCuadrados, double precio) {
        super(codigoProp, descripcionSobrePropiedad, direccion, metrosCuadrados, precio, TipoPropiedad.FINCA);
        this.agua = agua;
        this.luz = luz;
        this.tipoTerreno = tipoTerreno;
        this.vivienda = vivienda;
    }

    public TipoTerreno getTipoTerreno() {
        return tipoTerreno;
    }

    public void setTipoTerreno(TipoTerreno tipoTerreno) {
        this.tipoTerreno = tipoTerreno;
    }

    public boolean isLuz() {
        return luz;
    }

    public void setLuz(boolean luz) {
        this.luz = luz;
    }

    public boolean isAgua() {
        return agua;
    }

    public void setAgua(boolean agua) {
        this.agua = agua;
    }

    public boolean isVivienda() {
        return vivienda;
    }

    public void setVivienda(boolean vivienda) {
        this.vivienda = vivienda;
    }


    @Override
    public double beneficio(){
        return super.beneficio() * 1.25;
    }

    @Override
    public String toString() {
        return super.toString() +  
        		"\n\tTipo de terreno: " + tipoTerreno +
        		"\n\tLuz: " + (luz==true?"Si":"No") +
        		"\n\tAgua: " + (agua==true?"Si":"No") +
        		"\n\tVivienda: " + (vivienda==true?"Si":"No");
    }


    

}
