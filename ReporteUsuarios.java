public class ReporteUsuarios extends Reporte {

    public ReporteUsuarios() {
        super("Reporte de Usuarios");
    }

    @Override
    public String generarContenido() {
        return "Contenido del reporte de usuarios";
    }
}