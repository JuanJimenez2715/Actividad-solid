public class ExportadorExcel implements Exportador {

    @Override
    public void exportar(String titulo, String contenido) {
        System.out.println("Exportando " + titulo + " a Excel...");
        System.out.println(contenido);
    }
}