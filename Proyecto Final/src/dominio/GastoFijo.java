package dominio;

public class GastoFijo extends Gasto {
    public GastoFijo(String descripcion, double monto) {
        super(descripcion, monto);
    }

    // POLIMORFISMO DINÁMICO: Sobrescritura
    // El gasto fijo es exacto y no cambia, se proyecta tal cual al fin de mes.
    @Override
    public double calcularProyeccion() {
        return getMonto();
    }
}