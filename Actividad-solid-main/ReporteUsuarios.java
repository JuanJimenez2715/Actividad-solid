public class ReporteUsuarios extends Reporte {

    public ReporteUsuarios() {
        super("Reporte de Usuarios");
    }

    @Override
    public String generarContenido() {
        return "Usuarios registrados: 250";
    }
}