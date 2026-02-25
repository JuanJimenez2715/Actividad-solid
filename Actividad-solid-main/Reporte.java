public abstract class Reporte {

    protected String titulo;

    public Reporte(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public abstract String generarContenido();
}