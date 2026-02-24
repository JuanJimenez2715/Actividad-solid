public class ExportadorPDF implements Exportador {

    @Override
    public void exportar(String contenido) {
        System.out.println("Exportando a PDF...");
        System.out.println(contenido);
    }
}