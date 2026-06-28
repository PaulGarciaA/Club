package Club;

import java.util.ArrayList;
import java.util.List;

public class Socio {

    public enum Tipo { VIP, REGULAR }

    public static final double FONDOS_INICIALES_REGULARES = 50;
    public static final double FONDOS_INICIALES_VIP = 100;
    public static final double MONTO_MAXIMO_REGULARES = 1000;
    public static final double MONTO_MAXIMO_VIP = 5000;

    private final String cedula;
    private final String nombre;
    private double fondos;
    private final Tipo tipoSubscripcion;

    private final List<Factura> facturas;
    private final List<String> autorizados;

    public Socio(String cedula, String nombre, Tipo tipoSubscripcion) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.tipoSubscripcion = tipoSubscripcion;
        this.facturas = new ArrayList<>();
        this.autorizados = new ArrayList<>();
        this.fondos = (tipoSubscripcion == Tipo.VIP) ? FONDOS_INICIALES_VIP : FONDOS_INICIALES_REGULARES;
    }

    public String darNombre() { return nombre; }
    public String darCedula() { return cedula; }
    public double darFondos() { return fondos; }
    public Tipo darTipo() { return tipoSubscripcion; }
    public List<Factura> darFacturas() { return facturas; }
    public List<String> darAutorizados() { return autorizados; }

    private boolean existeAutorizado(String nombreAutorizado) {
        return autorizados.contains(nombreAutorizado);
    }

    private boolean tieneFacturaAsociada(String nombreAutorizado) {
        return facturas.stream().anyMatch(f -> f.darNombre().equals(nombreAutorizado));
    }

    public void aumentarFondos(double monto) throws Exception {
        double maximo = (tipoSubscripcion == Tipo.VIP) ? MONTO_MAXIMO_VIP : MONTO_MAXIMO_REGULARES;
        String tipoStr = (tipoSubscripcion == Tipo.VIP) ? "VIP" : "regular";

        if (fondos + monto > maximo) {
            throw new Exception("Con este monto se excederían los fondos máximos de un socio " + tipoStr + ". Ingrese una cantidad menor.");
        }
        this.fondos += monto;
    }

    public void registrarConsumo(String nombreConsumidor, String concepto, double valor) throws Exception {
        if (valor > fondos) {
            throw new Exception("El socio no posee fondos suficientes para este consumo.");
        }
        facturas.add(new Factura(nombreConsumidor, concepto, valor));
    }

    public void agregarAutorizado(String nombreAutorizado) throws Exception {
        if (nombreAutorizado.equals(this.nombre)) {
            throw new Exception("No puede agregar al propio socio como autorizado.");
        }
        if (fondos == 0) {
            throw new Exception("El socio no tiene fondos para financiar un nuevo autorizado.");
        }
        if (existeAutorizado(nombreAutorizado)) {
            throw new Exception("El autorizado ya existe.");
        }
        autorizados.add(nombreAutorizado);
    }

    public void eliminarAutorizado(String nombreAutorizado) throws Exception {
        if (tieneFacturaAsociada(nombreAutorizado)) {
            throw new Exception(nombreAutorizado + " tiene una factura sin pagar.");
        }

        boolean eliminado = autorizados.remove(nombreAutorizado);
        if (!eliminado) {
            throw new Exception("El autorizado no se encontró.");
        }
    }

    public void pagarFactura(int indiceFactura) throws Exception {
        if (indiceFactura < 0 || indiceFactura >= facturas.size()) {
            throw new Exception("El índice de la factura no es válido.");
        }

        Factura factura = facturas.get(indiceFactura);
        if (factura.darValor() > fondos) {
            throw new Exception("El socio no posee fondos suficientes para pagar esta factura.");
        }

        fondos -= factura.darValor();
        facturas.remove(indiceFactura);
    }

    public double darTotalConsumos() {
        return facturas.stream()
                .mapToDouble(Factura::darValor)
                .sum();
    }

    public boolean tieneFacturasPendientes() {
        return !facturas.isEmpty();
    }

    public int darCantidadAutorizados() {
        return autorizados.size();
    }

    @Override
    public String toString() {
        return cedula + " - " + nombre + " (" + tipoSubscripcion + ")";
    }
}