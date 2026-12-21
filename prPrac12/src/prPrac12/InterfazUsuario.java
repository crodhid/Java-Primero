package prPrac12;
public interface InterfazUsuario {

    //Método que añade el libro a la coleccion donde se almacenan los libros sacados por cada usuario
    public boolean sacaLibro(Libro lib);

    //Este metodo informa de cuantos libros ha sacado el usuario
    public int cantidadLibrosSacados();

    //Método que informa si ese usuario puede sacar mas libros o no
    public boolean puedeSacarMasLibros();

    //Método al que le especificas el título y lo sacas de la colección que tiene el usuario de libros para devolverlo
    public Libro devuelveLibro(String tit);
}
