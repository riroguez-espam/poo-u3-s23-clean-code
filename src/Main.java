import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProcesadorPedidos procesador = new ProcesadorPedidos();
        Pedido pedidoVip = new Pedido("PED-01", "Ana Perez", 3, 40.00, true);
        Pedido pedidoMayoreo = new Pedido("PED-02", "Luis Mora", 6, 20.00, false);

        System.out.println(procesador.procesar(pedidoVip));
        System.out.println(procesador.procesar(pedidoMayoreo));

        AnalizadorCalidad analizador = new AnalizadorCalidad();
        String[] codigoLimpio = {
            "double precioUnitario = 15.0;",
            "int cantidadProductos = 3;"
        };
        String[] codigoConAlertas = {
            "int x = 5;",
            "try { guardar(); } catch (Exception e) { }"
        };

        System.out.println("Alertas codigo limpio: " + analizador.analizar(codigoLimpio).size());
        List<String> hallazgos = analizador.analizar(codigoConAlertas);
        System.out.println("Alertas codigo con fallos: " + hallazgos.size());
        for (String h : hallazgos) {
            System.out.println(" - " + h);
        }
    }
}
