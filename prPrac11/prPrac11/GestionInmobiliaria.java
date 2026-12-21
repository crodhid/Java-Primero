package prPrac11;
public interface GestionInmobiliaria {

    public boolean añade (Propiedades ob);
    public Propiedades buscar(int cod);
    public boolean buscarSiExiste(Propiedades p);
    public boolean borraPropiedadCodigo(int cod);
    public boolean borra(Propiedades p);

}
