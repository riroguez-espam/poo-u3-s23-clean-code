public class Pedido {
    private final String codigo;
    private final String cliente;
    private final int cantidad;
    private final double precioUnitario;
    private final boolean esVip;

    public Pedido(String codigo, String cliente, int cantidad, double precioUnitario, boolean esVip) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.esVip = esVip;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCliente() {
        return cliente;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public boolean isEsVip() {
        return esVip;
    }
}
