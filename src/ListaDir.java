import java.io.File;

public class ListaDir {
    private String[] args;

    public ListaDir(String[] args) {
        this.args = args;
    }

    public void ejecutar(){
        if (args.length == 0) {
            System.out.println("Uso del programa: java -jar listaDir.jar <nombreDirectorio>");
        } else {
            String directorio = args[0];

            listarDirectorios(new File(directorio), 0);
        }
    }

    public void listarDirectorios(File fArchivo, int nivel) {
        if (fArchivo.isDirectory()) {
            System.out.println(tabulaciones(nivel) + fArchivo.getName());

            File[] archivosDirPadre = fArchivo.listFiles();
            if (archivosDirPadre != null) {
                for (File fArchivoHijo: archivosDirPadre) {
                    if (fArchivoHijo.isDirectory()) {
                        listarDirectorios(fArchivoHijo, nivel + 1);
                    } else if (fArchivoHijo.isFile()) {
                        System.out.println(tabulaciones(nivel + 1) + fArchivoHijo.getName());
                    }
                }
            }
        } else {
            System.out.println("El directorio proporcionado no es válido");
        }
    }

    public String tabulaciones(int nivel) {
        StringBuilder tabs = new StringBuilder();
        for (int i = 0; i <= nivel; i++) {
            tabs.append("\t");
        }
        return tabs.toString();
    }
}

