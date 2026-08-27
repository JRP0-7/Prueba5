package prueba5;

import java.io.File;
import java.util.ArrayList;

public class BusquedaArchivos {
    private int txt = 0;
    private int java = 0;
    private int pdf = 0;
    private int otros = 0;
    private boolean Encontro = false;

    public void contar(File f) {
        File[] hijos = f.listFiles();
        if (hijos == null) {
            return;
        }

        for (File h : hijos) {
            if (h.isDirectory()) {
                contar(h);
            } else {
                String nombre = h.getName().toLowerCase();
                if (nombre.endsWith(".txt")) {
                    txt++;
                } else if (nombre.endsWith(".java")) {
                    java++;
                } else if (nombre.endsWith(".pdf")) {
                    pdf++;
                } else {
                    otros++;
                }
            }
        }
    }

    public String genResumen() {
        String resumen = "";
        resumen += "TXT: " + txt + " archivos\n";
        resumen += "JAVA: " + java + " archivos\n";
        resumen += "PDF: " + pdf + " archivos\n";
        resumen += "OTROS: " + otros + " archivos\n";
        return resumen;
    }

    public void buscar(File f, String texto, ArrayList<String> resultados) {
        File[] hijos = f.listFiles();
        if (hijos == null) {
            return;
        }

        for (File h : hijos) {
            if (h.isDirectory()) {
                buscar(h, texto, resultados);
            } else if (h.getName().toLowerCase().contains(texto.toLowerCase())) {
                resultados.add(h.getAbsolutePath());
                Encontro = true;
            }
        }
    }

    public boolean isEncontro() {
        return Encontro;
    }
}
