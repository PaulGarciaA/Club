package Club;

import java.util.List;
import java.util.Scanner;
import Club.Socio.Tipo;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Club club = new Club();
        int opcion;

        do {
            System.out.println("\n--- MENÚ DEL CLUB ---");
            System.out.println("1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio.");
            System.out.println("5. Aumentar fondos de la cuenta de un socio.");
            System.out.println("6. Ver total de consumos de un socio.");
            System.out.println("7. Eliminar un socio del club.");
            System.out.println("8. Ver lista de todos los socios.");
            System.out.println("9. Salir");
            System.out.print("Ingrese una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
                opcion = 0;
                continue;
            }

            switch (opcion) {
                case 1 -> {
                    try {
                        System.out.print("Ingrese la cédula: ");
                        String cedula = sc.nextLine();
                        System.out.print("Ingrese el nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Ingrese tipo (VIP/REGULAR): ");
                        String tipoStr = sc.nextLine();

                        Tipo tipo = tipoStr.equalsIgnoreCase("VIP") ? Tipo.VIP : Tipo.REGULAR;
                        club.afiliarSocio(cedula, nombre, tipo);
                        System.out.println("Socio afiliado correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 2 -> {
                    try {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.nextLine();
                        System.out.print("Ingrese el nombre del autorizado: ");
                        String autorizado = sc.nextLine();

                        club.agregarAutorizadoSocio(cedula, autorizado);
                        System.out.println("Autorizado agregado correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 3 -> {
                    try {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.nextLine();
                        List<Factura> facturas = club.darFacturasSocio(cedula);

                        if (facturas.isEmpty()) {
                            System.out.println("No hay facturas para este socio.");
                        } else {
                            for (int i = 0; i < facturas.size(); i++) {
                                System.out.println(i + ". " + facturas.get(i));
                            }
                            System.out.print("Ingrese el índice de la factura a pagar: ");
                            int idx = Integer.parseInt(sc.nextLine());

                            club.pagarFacturaSocio(cedula, idx);
                            System.out.println("Factura pagada correctamente.");
                        }
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 4 -> {
                    try {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.nextLine();
                        System.out.print("Ingrese el nombre de la persona que consumió: ");
                        String nombre = sc.nextLine();
                        System.out.print("Ingrese el concepto: ");
                        String concepto = sc.nextLine();
                        System.out.print("Ingrese el valor: ");
                        double valor = Double.parseDouble(sc.nextLine());

                        club.registrarConsumo(cedula, nombre, concepto, valor);
                        System.out.println("Consumo registrado correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 5 -> {
                    try {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.nextLine();
                        System.out.print("Ingrese el monto a adicionar: ");
                        double monto = Double.parseDouble(sc.nextLine());

                        club.aumentarFondosSocio(cedula, monto);
                        System.out.println("Fondos aumentados correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 6 -> {
                    try {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.nextLine();
                        double total = club.darTotalConsumosSocio(cedula);
                        System.out.println("El total de consumos del socio es: $" + total);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 7 -> {
                    try {
                        System.out.print("Ingrese la cédula del socio a eliminar: ");
                        String cedula = sc.nextLine();
                        club.eliminarSocio(cedula);
                        System.out.println("Socio eliminado correctamente del club.");
                    } catch (Exception e) {
                        System.out.println("No se pudo eliminar: " + e.getMessage());
                    }
                }
                case 8 -> {
                    List<Socio> lista = club.darListaSocios();
                    if (lista.isEmpty()) {
                        System.out.println("No hay socios registrados en el club todavía.");
                    } else {
                        System.out.println("\n--- LISTA DE SOCIOS REGISTRADOS ---");
                        for (Socio s : lista) {
                            System.out.println("- Cédula: " + s.darCedula() + " | Nombre: " + s.darNombre() + " | Tipo: " + s.darTipo() + " | Fondos: $" + s.darFondos());
                        }
                    }
                }
                case 9 -> System.out.println("¡Gracias por usar el sistema!");
                default -> System.out.println("Opción inválida, intente de nuevo.");
            }
        } while (opcion != 9);

        sc.close();
    }
}