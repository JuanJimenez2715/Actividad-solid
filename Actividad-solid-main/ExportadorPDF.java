public class ExportadorPDF implements Exportador {

    @Override
    public void exportar(String titulo, String contenido) {
        System.out.println("Exportando " + titulo + " a PDF...");
        System.out.println(contenido);
    }
}