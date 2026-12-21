public class Juego {
   private String  nombreJuego; 
   private Plataforma plataformaJuego;
   private int unidadesVendidas;

    public Juego(String nombreJuego, Plataforma plataformaJuego, int unidadesVendidas) {
        this.nombreJuego = nombreJuego;
        this.plataformaJuego = plataformaJuego;
        this.unidadesVendidas = unidadesVendidas;
    }

    public String getNombreJuego() {
        return nombreJuego;
    }

    public void setNombreJuego(String nombreJuego) {
        this.nombreJuego = nombreJuego;
    }

    public Plataforma getPlataformaJuego() {
        return plataformaJuego;
    }

    public void setPlataformaJuego(Plataforma plataformaJuego) {
        this.plataformaJuego = plataformaJuego;
    }

    public int getUnidadesVendidas() {
        return unidadesVendidas;
    }

    public void setUnidadesVendidas(int unidadesVendidas) {
        this.unidadesVendidas = unidadesVendidas;
    }


    @Override
    public String toString(){
        return nombreJuego + ", plataforma " + plataformaJuego + ", " + unidadesVendidas + " unidades vendidas";
    }

}
