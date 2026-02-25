public class ReporteInventario extends Reporte {

    public ReporteInventario() {
        super("Reporte de Inventario");
    }

    @Override
    public String generarContenido() {
        return "Contenido del reporte de inventario";
    }
}