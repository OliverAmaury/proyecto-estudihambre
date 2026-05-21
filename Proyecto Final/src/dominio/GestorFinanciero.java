package dominio;

import java.util.ArrayList;

public class GestorFinanciero {
    private Estudiante estudiante;
    private ArrayList<Gasto> gastosFijos;
    private ArrayList<Gasto> gastosVariables;
    private ArrayList<Gasto> gastosHormiga;

    public GestorFinanciero() {
        this.estudiante = new Estudiante();
        this.gastosFijos = new ArrayList<>();
        this.gastosVariables = new ArrayList<>();
        this.gastosHormiga = new ArrayList<>();
    }

    public Estudiante getEstudiante() { return estudiante; }
    public ArrayList<Gasto> getGastosFijos() { return gastosFijos; }
    public ArrayList<Gasto> getGastosVariables() { return gastosVariables; }
    public ArrayList<Gasto> getGastosHormiga() { return gastosHormiga; }

    public void registrarPerfil(int tipo, double ingreso) {
        estudiante.setTipoEstudiante(tipo);
        estudiante.setIngresoMensual(ingreso);
        cargarGastosEjemplo(tipo);
    }

    private void cargarGastosEjemplo(int tipo) {
        gastosFijos.clear();
        gastosVariables.clear();
        gastosHormiga.clear();

        if (tipo == 1) { // Vive con padres
            gastosHormiga.add(new GastoHormiga("Café", 45));
            gastosVariables.add(new GastoVariable("Comida fuera", 320));
        } else if (tipo == 2) { // Renta
            gastosFijos.add(new GastoFijo("Renta", 1800));
            gastosFijos.add(new GastoFijo("Servicios", 650));
            gastosHormiga.add(new GastoHormiga("Café", 45));
            gastosVariables.add(new GastoVariable("Comida", 450));
        } else if (tipo == 3) { // Trabaja y estudia
            gastosFijos.add(new GastoFijo("Transporte", 600));
            gastosHormiga.add(new GastoHormiga("Café", 45));
            gastosVariables.add(new GastoVariable("Comida", 380));
        } else if (tipo == 4) { // Becario
            gastosHormiga.add(new GastoHormiga("Café", 45));
            gastosVariables.add(new GastoVariable("Transporte", 250));
        }
    }

    // POLIMORFISMO ESTÁTICO (Sobrecarga de métodos) - Versión 1
    // Razón: Recibe los datos sueltos (primitivos) cuando el usuario los ingresa desde consola.
    public void agregarGasto(int tipoGasto, String descripcion, double monto) {
        Gasto nuevo = switch (tipoGasto) {
            case 1 -> new GastoFijo(descripcion, monto);
            case 2 -> new GastoVariable(descripcion, monto);
            case 3 -> new GastoHormiga(descripcion, monto);
            default -> throw new IllegalArgumentException("Tipo de gasto inválido");
        };

        switch (tipoGasto) {
            case 1 -> gastosFijos.add(nuevo);
            case 2 -> gastosVariables.add(nuevo);
            case 3 -> gastosHormiga.add(nuevo);
        }
    }

    // POLIMORFISMO ESTÁTICO (Sobrecarga de métodos) - Versión 2
    // Razón: Recibe directamente un objeto de tipo Gasto. Útil si se cargan datos de un archivo o base de datos.
    public void agregarGasto(Gasto nuevoGasto) {
        if (nuevoGasto instanceof GastoFijo) {
            gastosFijos.add(nuevoGasto);
        } else if (nuevoGasto instanceof GastoVariable) {
            gastosVariables.add(nuevoGasto);
        } else if (nuevoGasto instanceof GastoHormiga) {
            gastosHormiga.add(nuevoGasto);
        }
    }

    public double calcularTotalGastos() {
        return calcularTotal(gastosFijos) + calcularTotal(gastosVariables) + calcularTotal(gastosHormiga);
    }

    private double calcularTotal(ArrayList<Gasto> lista) {
        return lista.stream().mapToDouble(Gasto::getMonto).sum();
    }

    public void eliminarUltimoGasto() {
        if (!gastosHormiga.isEmpty()) gastosHormiga.remove(gastosHormiga.size()-1);
        else if (!gastosVariables.isEmpty()) gastosVariables.remove(gastosVariables.size()-1);
        else if (!gastosFijos.isEmpty()) gastosFijos.remove(gastosFijos.size()-1);
    }
}