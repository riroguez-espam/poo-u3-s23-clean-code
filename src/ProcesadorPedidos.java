import java.util.Locale;

public class ProcesadorPedidos {
    // TODO 1: Refactorizar nombres confusos y dividir este metodo extenso en metodos cortos y cohesivos:
    // - calcularSubtotal(Pedido pedido)
    // - calcularDescuento(Pedido pedido, double subtotal)  [15% si VIP; 8% si cantidad >= 5; sino 0]
    // - formatearResumen(Pedido pedido, double totalFinal) [formato Locale.US]
    // Mantener la firma publica procesar(Pedido pedido) para preservar compatibilidad con Main.java.
    public String procesar(Pedido p) {
        double s = p.getCantidad() * p.getPrecioUnitario();
        double d = 0.0;
        if (p.isEsVip()) {
            d = s * 0.15;
        } else {
            if (p.getCantidad() >= 5) {
                d = s * 0.08;
            }
        }
        double n = s - d;
        double i = n * 0.15;
        double t = n + i;
        return String.format(Locale.US, "Pedido %s (%s) -> Total=%.2f", p.getCodigo(), p.getCliente(), t);
    }
}
