public class ExportadorCSV implements Exportador {

    @Override
    public void exportar(String contenido) {
        System.out.println("Exportando a CSV...");
        System.out.println(contenido);
    }
}