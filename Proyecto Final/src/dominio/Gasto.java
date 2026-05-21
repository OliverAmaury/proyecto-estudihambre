package dominio;

public abstract class Gasto {
    private String descripcion;
    private double monto;

    public Gasto(String descripcion, double monto) {
        setDescripcion(descripcion);
        setMonto(monto);
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía");
        }
        this.descripcion = descripcion.trim();
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }
        this.monto = monto;
    }

    // POLIMORFISMO DINÁMICO
    public double calcularProyeccion() {
        return this.monto;
    }

    @Override
    public String toString() {
        return descripcion + " - $" + String.format("%.2f", monto);
    }
}