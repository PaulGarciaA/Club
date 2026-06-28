package Club;

import java.util.ArrayList;
import java.util.List;

public class Club {

    private final List<Socio> socios;

    public Club() {
        this.socios = new ArrayList<>();
    }

    public Socio buscarSocio(String cedulaSocio) {
        return socios.stream()
                .filter(s -> s.darCedula().equals(cedulaSocio))
                .findFirst()
                .orElse(null);
    }

    public void afiliarSocio(String cedula, String nombre, Socio.Tipo tipo) throws Exception {
        if (buscarSocio(cedula) != null) {
            throw new Exception("Ya existe un socio con la cédula ingresada.");
        }
        if (cedula == null || cedula.isBlank() || nombre == null || nombre.isBlank()) {
            throw new Exception("La cédula y el nombre son campos obligatorios.");
        }
        socios.add(new Socio(cedula, nombre, tipo));
    }

    public void agregarAutorizadoSocio(String cedulaSocio, String nombreAutorizado) throws Exception {
        Socio socio = buscarSocio(cedulaSocio);
        if (socio == null) {
            throw new Exception("El socio no existe.");
        }
        if (nombreAutorizado == null || nombreAutorizado.isBlank()) {
            throw new Exception("El nombre del autorizado no puede estar vacío.");
        }
        socio.agregarAutorizado(nombreAutorizado);
    }

    public void registrarConsumo(String cedulaSocio, String nombreConsumidor, String concepto, double valor) throws Exception {
        Socio socio = buscarSocio(cedulaSocio);
        if (socio == null) {
            throw new Exception("El socio no existe.");
        }

        boolean esSocio = socio.darNombre().equals(nombreConsumidor);
        boolean esAutorizado = socio.darAutorizados().contains(nombreConsumidor);

        if (!esSocio && !esAutorizado) {
            throw new Exception("La persona que realizó el consumo no es el socio ni está autorizada.");
        }
        socio.registrarConsumo(nombreConsumidor, concepto, valor);
    }

    public List<Factura> darFacturasSocio(String cedulaSocio) throws Exception {
        Socio socio = buscarSocio(cedulaSocio);
        if (socio == null) {
            throw new Exception("El socio no existe.");
        }
        return socio.darFacturas();
    }

    public void pagarFacturaSocio(String cedulaSocio, int facturaIndice) throws Exception {
        Socio socio = buscarSocio(cedulaSocio);
        if (socio == null) {
            throw new Exception("El socio no existe.");
        }
        socio.pagarFactura(facturaIndice);
    }

    public void aumentarFondosSocio(String cedulaSocio, double valor) throws Exception {
        if (valor < 0) {
            throw new Exception("El valor a aumentar debe ser mayor o igual a cero.");
        }
        Socio socio = buscarSocio(cedulaSocio);
        if (socio == null) {
            throw new Exception("El socio no existe.");
        }
        socio.aumentarFondos(valor);
    }

    public double darTotalConsumosSocio(String cedulaSocio) throws Exception {
        Socio socio = buscarSocio(cedulaSocio);
        if (socio == null) {
            throw new Exception("El socio no existe.");
        }
        return socio.darTotalConsumos();
    }

    public boolean sePuedeEliminarSocio(String cedulaSocio) throws Exception {
        Socio socio = buscarSocio(cedulaSocio);

        if (socio == null) {
            throw new Exception("No existe un socio con la cédula recibida.");
        }
        if (socio.darTipo() == Socio.Tipo.VIP) {
            throw new Exception("No se pueden eliminar socios de tipo VIP.");
        }
        if (socio.tieneFacturasPendientes()) {
            throw new Exception("No se pueden eliminar socios con facturas pendientes de pago.");
        }
        if (socio.darCantidadAutorizados() > 1) {
            throw new Exception("No se puede eliminar un socio con más de un autorizado.");
        }

        return true;
    }

    public void eliminarSocio(String cedulaSocio) throws Exception {
        Socio socio = buscarSocio(cedulaSocio);
        if (sePuedeEliminarSocio(cedulaSocio)) {
            socios.remove(socio);
        }
    }

    public List<Socio> darListaSocios() {
        return socios;
    }

    public String metodo1() { return "respuesta1"; }
    public String metodo2() { return "respuesta2"; }
}