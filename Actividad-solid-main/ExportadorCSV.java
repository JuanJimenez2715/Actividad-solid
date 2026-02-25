public class ExportadorCSV implements Exportador {

    @Override
    public void exportar(String titulo, String contenido) {
        System.out.println("Exportando " + titulo + " a CSV...");
        System.out.println(contenido);
    }
}