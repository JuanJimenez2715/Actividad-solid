import java.util.ArrayList;
import java.util.List;

public class GestorReporte {

    private Exportador exportador;
    private List<Filtro> filtros;

    public GestorReporte(Exportador exportador) {
        this.exportador = exportador;
        this.filtros = new ArrayList<>();
    }

    public void agregarFiltro(Filtro filtro) {
        filtros.add(filtro);
    }

    public void generarYExportar(Reporte reporte) {

        String contenido = reporte.generarContenido();

        // Aplicar filtros
        for (Filtro filtro : filtros) {
            contenido = filtro.aplicar(contenido);
        }

        exportador.exportar(reporte.getTitulo(), contenido);
    }
}