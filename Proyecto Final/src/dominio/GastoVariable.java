package dominio;

public class GastoVariable extends Gasto {
    public GastoVariable(String descripcion, double monto) {
        super(descripcion, monto);
    }

    // POLIMORFISMO DINÁMICO: Sobrescritura
    // Al ser variable, le agregamos un 10% extra como margen de error en la proyección.
    @Override
    public double calcularProyeccion() {
        return getMonto() * 1.10;
    }
}