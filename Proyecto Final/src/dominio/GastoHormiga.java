package dominio;

public class GastoHormiga extends Gasto {
    public GastoHormiga(String descripcion, double monto) {
        super(descripcion, monto);
    }

    // POLIMORFISMO DINÁMICO: Sobrescritura
    // Los gastos hormiga suelen salirse de control. Lo multiplicamos por 1.25 (25% extra) como penalización.
    @Override
    public double calcularProyeccion() {
        return getMonto() * 1.25;
    }
}