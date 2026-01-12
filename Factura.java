public class Factura {
    private String concepto;
    private double valor;
    private String nombre;

    public Factura(String concepto, double valor, String nombre) {
        this.concepto = concepto;
        this.valor = valor;
        this.nombre = nombre;
    }

    public double darValor() {
        return valor;
    }

    public String toString() {
        return "Concepto: " + concepto + " | Valor: $" + valor + " | Autor: " + nombre;
    }
}