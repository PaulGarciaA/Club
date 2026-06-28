package Club;

public class Factura {

    private final String concepto;
    private final double valor;
    private final String nombre;

    public Factura(String nombre, String concepto, double valor) {
        this.nombre = nombre;
        this.concepto = concepto;
        this.valor = valor;
    }

    public String darConcepto() { return concepto; }
    public double darValor() { return valor; }
    public String darNombre() { return nombre; }

    @Override
    public String toString() {
        return String.format("%s    $%s    (%s)", concepto, valor, nombre);
    }
}