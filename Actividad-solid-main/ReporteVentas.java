public class ReporteVentas extends Reporte {

    public ReporteVentas() {
        super("Reporte de Ventas");
    }

    @Override
    public String generarContenido() {
        return "Ventas totales: $15.000";
    }
}