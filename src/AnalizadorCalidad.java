import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class AnalizadorCalidad {
    private static final int MAX_LINEAS_BLOQUE = 20;
    private static final Pattern PATRON_CATCH_VACIO = Pattern.compile("catch\\s*\\([^)]*\\)\\s*\\{\\s*\\}");
    private static final Pattern PATRON_VARIABLE_UNA_LETRA = Pattern.compile("\\b(int|double|String)\\s+[a-zA-Z]\\s*(=|;)");

    // TODO 2: Implementa reglas de analisis estatico para catch vacio, variable de una letra y bloque > 20 lineas.
    public List<String> analizar(String[] lineas) {
        List<String> alertas = new ArrayList<>();
        if (lineas == null) {
            return alertas;
        }

        if (lineas.length > MAX_LINEAS_BLOQUE) {
            alertas.add("Bloque extenso: " + lineas.length + " lineas (maximo permitido: " + MAX_LINEAS_BLOQUE + ")");
        }

        for (int indice = 0; indice < lineas.length; indice++) {
            String linea = lineas[indice];
            if (linea == null) {
                continue;
            }
            analizarLinea(linea, indice + 1, alertas);
        }

        return alertas;
    }

    private void analizarLinea(String linea, int numeroLinea, List<String> alertas) {
        if (PATRON_CATCH_VACIO.matcher(linea).find()) {
            alertas.add("Linea " + numeroLinea + ": bloque catch vacio detectado");
        }
        if (PATRON_VARIABLE_UNA_LETRA.matcher(linea).find()) {
            alertas.add("Linea " + numeroLinea + ": declaracion de variable de una sola letra");
        }
    }
}
