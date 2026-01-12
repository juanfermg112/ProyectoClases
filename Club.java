import java.util.ArrayList;

public class Club {
    private ArrayList<Socio> socios;
    private final int MAXIMO_VIP = 3;

    public Club() {
        this.socios = new ArrayList<>();
    }

    public void afiliarSocio(String cedula, String nombre, Tipo tipo) {
        if (buscarSocio(cedula) != null) {
            System.out.println("El socio ya existe.");
            return;
        }
        if (tipo == Tipo.VIP && contarSociosVIP() >= MAXIMO_VIP) {
            System.out.println("Cupo VIP lleno.");
            return;
        }
        socios.add(new Socio(cedula, nombre, tipo));
        System.out.println("Socio afiliado correctamente");
    }

    public Socio buscarSocio(String cedula) {
        for (Socio s : socios) {
            if (s.darCedula().equals(cedula)) return s;
        }
        return null; // Retorna null si no existe
    }

    public int contarSociosVIP() {
        int c = 0;
        for (Socio s : socios) {
            if (s.darTipo() == Tipo.VIP) c++;
        }
        return c;
    }

    public void eliminarAutorizadoSocio(String cedulaSocio, String nombreAutorizado) {
        Socio s = buscarSocio(cedulaSocio);
        if(s != null) {
            s.eliminarAutorizado(nombreAutorizado);
        }
    }

    // --- MÉTODOS DEL PDF ---

    // Copiado textual de 
    public double calcularTotalConsumosSocio(String cedula) {
        double totalConsumos = 0;
        Socio socio = buscarSocio(cedula);

        if (socio == null) {
            System.out.println("No existe un socio con la cédula: " + cedula);
            return 0;
        }

        ArrayList<Factura> facturas = socio.darFacturas();
        for (Factura factura : facturas) {
            totalConsumos += factura.darValor();
        }
        return totalConsumos;
    }


    public boolean sePuedeEliminarSocio(String cedula) {
        Socio socio = buscarSocio(cedula);

        if (socio == null) {
            System.out.println("No existe un socio con ese numero de cedula:" + cedula);
            return false;
        }

        if (socio.darTipo() == Tipo.VIP) {
            System.out.println("No se puede eliminar un socio de tipo VIP");
            return false;
        }

        if (!socio.darFacturas().isEmpty()) {
            System.out.println("No se puede eliminar un socio con facturas a pagar");
            return false;
        }

        if (socio.darAutorizados().size() > 1) {
            System.out.println("No se puede eliminar un socio con mas de 1 autorizado");
            return false;
        }

        return true;
    }
}