public class FiltroMayusculas implements Filtro {

    @Override
    public String aplicar(String contenido) {
        return contenido.toUpperCase();
    }
}