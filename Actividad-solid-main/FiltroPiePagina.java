public class FiltroPiePagina implements Filtro {

    @Override
    public String aplicar(String contenido) {
        return contenido + "\n--- Fin del Reporte ---";
    }
}