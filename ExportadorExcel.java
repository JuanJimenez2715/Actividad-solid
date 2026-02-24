public class ExportadorExcel implements Exportador {

    @Override
    public void exportar(String contenido) {
        System.out.println("Exportando a Excel...");
        System.out.println(contenido);
    }
}