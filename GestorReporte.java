public class GestorReporte {

    private Exportador exportador;

    public GestorReporte(Exportador exportador) {
        this.exportador = exportador;
    }

    public void generarYExportar(Reporte reporte) {
        String contenido = reporte.generarContenido();
        exportador.exportar(contenido);
    }
}