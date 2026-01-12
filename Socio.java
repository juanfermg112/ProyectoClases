import java.util.ArrayList;

public class Socio {
    private String cedula;
    private String nombre;
    private double fondos;
    private Tipo tipoSuscripcion;
    private ArrayList<Factura> facturas;
    private ArrayList<String> autorizados;

    public Socio(String cedula, String nombre, Tipo tipo) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.tipoSuscripcion = tipo;
        // Lógica básica de fondos según el enunciado original
        this.fondos = (tipo == Tipo.VIP) ? 100 : 50;
        this.facturas = new ArrayList<>();
        this.autorizados = new ArrayList<>();
    }

    // Getters necesarios para la clase Club
    public String darCedula() { return cedula; }
    public String darNombre() { return nombre; }
    public Tipo darTipo() { return tipoSuscripcion; }
    public ArrayList<Factura> darFacturas() { return facturas; }
    public ArrayList<String> darAutorizados() { return autorizados; }
    public double darFondos() { return fondos; }

    // Métodos operativos básicos
    public void registrarConsumo(String concepto, double valor, String autor) {
        if (fondos >= valor) {
            Factura nueva = new Factura(concepto, valor, autor);
            facturas.add(nueva);
        } else {
            System.out.println("Fondos insuficientes para registrar consumo.");
        }
    }

    public void pagarFactura(int indice) {
        if (indice >= 0 && indice < facturas.size()) {
            Factura f = facturas.get(indice);
            if (fondos >= f.darValor()) {
                fondos -= f.darValor();
                facturas.remove(indice);
                System.out.println("¡Factura pagada exitosamente!");
            } else {
                System.out.println("No tiene fondos suficientes para pagar esta factura.");
            }
        }
    }

    public void agregarAutorizado(String nombre) {
        autorizados.add(nombre);
        System.out.println("Autorizado agregado correctamente.");
    }

    public void eliminarAutorizado(String nombre) {
        if(autorizados.remove(nombre)){
            System.out.println("Autorizado eliminado exitosamente");
        } else {
            System.out.println("El autorizado no existe.");
        }
    }

    public void aumentarFondos(double cantidad) {
        fondos += cantidad;
        System.out.println("Nuevos fondos: $" + fondos);
    }
}