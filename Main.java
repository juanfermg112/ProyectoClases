import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Club c = new Club();
        Scanner sc = new Scanner(System.in);
        int op = 0;

        do {
            // CAMBIO 1: El diseño del menú es diferente (más "minimalista")
            System.out.println("\n=================================");
            System.out.println("   SISTEMA DE GESTIÓN DE CLUB    ");
            System.out.println("=================================");
            System.out.println("[1] Nuevo Socio");
            System.out.println("[2] Agregar Autorizado");
            System.out.println("[3] Pagar Deuda");
            System.out.println("[4] Nuevo Consumo");
            System.out.println("[5] Cargar Fondos");
            System.out.println("[6] Ver Total Deuda (Socio)");
            System.out.println("[7] Verificar si puede Darse de Baja");
            System.out.println("[8] Quitar Autorizado");
            System.out.println("[9] Salir");
            System.out.print(">> Seleccione operación: ");

            try {
                op = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("(!) Error: Ingrese solo números.");
                continue;
            }

            switch (op) {
                case 1:
                    System.out.println("\n--- REGISTRO DE SOCIOS ---");
                    // CAMBIO 2: Preguntas más cortas y directas
                    System.out.print("Cédula/ID: "); String ced = sc.nextLine();
                    System.out.print("Nombre completo: "); String nom = sc.nextLine();
                    System.out.print("Suscripción (1=Regular / 2=VIP): ");
                    int t = Integer.parseInt(sc.nextLine());
                    // La lógica es la misma, el mensaje cambia
                    c.afiliarSocio(ced, nom, (t==2 ? Tipo.VIP : Tipo.REGULAR));
                    break;

                case 2:
                    System.out.println("\n--- AUTORIZACIONES ---");
                    System.out.print("ID del Socio Titular: ");
                    Socio sAuth = c.buscarSocio(sc.nextLine());
                    if(sAuth != null) {
                        System.out.print("Nombre del invitado a autorizar: ");
                        sAuth.agregarAutorizado(sc.nextLine());
                    } else { System.out.println("(!) Socio no encontrado en base de datos."); }
                    break;

                case 3:
                    System.out.println("\n--- CAJA / PAGOS ---");
                    System.out.print("ID del Socio: ");
                    Socio sPag = c.buscarSocio(sc.nextLine());
                    if(sPag != null) {
                        System.out.println(">> Facturas pendientes de pago:");
                        int i=0;
                        for(Factura f : sPag.darFacturas()) {
                            // CAMBIO 3: Formato de lista con corchetes
                            System.out.println("[" + i + "] " + f.toString());
                            i++;
                        }
                        System.out.print("Digite el número de factura a cancelar: ");
                        sPag.pagarFactura(Integer.parseInt(sc.nextLine()));
                    } else { System.out.println("(!) ID no reconocido."); }
                    break;

                case 4:
                    System.out.println("\n--- PUNTO DE VENTA (CONSUMO) ---");
                    System.out.print("ID Cliente: ");
                    Socio sCons = c.buscarSocio(sc.nextLine());
                    if(sCons != null) {
                        System.out.print("Producto/Servicio: "); String conc = sc.nextLine();
                        System.out.print("Costo ($): "); double val = Double.parseDouble(sc.nextLine());
                        sCons.registrarConsumo(conc, val, sCons.darNombre());
                        System.out.println("[OK] Transacción registrada.");
                    } else { System.out.println("(!) Cliente no existe."); }
                    break;

                case 5:
                    System.out.println("\n--- RECARGA DE BILLETERA ---");
                    System.out.print("ID Socio: ");
                    Socio sFond = c.buscarSocio(sc.nextLine());
                    if(sFond != null) {
                        System.out.println("Saldo actual: $" + sFond.darFondos());
                        System.out.print("Monto a recargar: ");
                        sFond.aumentarFondos(Double.parseDouble(sc.nextLine()));
                    }
                    break;

                case 6:
                    System.out.print("\nConsultar ID de Socio: ");
                    String cedula6 = sc.nextLine();
                    double consumo = c.calcularTotalConsumosSocio(cedula6);
                    // Solo mostramos si hay socio, para que se vea limpio
                    if(c.buscarSocio(cedula6) != null) {
                        System.out.println(">>> Deuda Total Acumulada: $" + consumo);
                    }
                    break;

                case 7:
                    System.out.print("\nVerificar eliminación para ID: ");
                    String cedula7 = sc.nextLine();
                    if(c.sePuedeEliminarSocio(cedula7)) {
                        System.out.println(">> ESTATUS: APROBADO. El socio puede ser eliminado.");
                    } else {
                        System.out.println(">> ESTATUS: DENEGADO. Verifique las restricciones arriba.");
                    }
                    break;

                case 8:
                    System.out.println("\n--- GESTIÓN DE INVITADOS ---");
                    System.out.print("ID Socio Titular: ");
                    String cedula8 = sc.nextLine();
                    System.out.print("Nombre del autorizado a remover: ");
                    String nombreAuth = sc.nextLine();
                    c.eliminarAutorizadoSocio(cedula8, nombreAuth);
                    break;
            }

        } while (op != 9);
    }
}