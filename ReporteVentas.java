public class ReporteVentas extends Reporte {

    public ReporteVentas() {
        super("Reporte de Ventas");
    }

    @Override
    public String generarContenido() {
        return "Contenido del reporte de ventas";
    }
}