package dominio;

public class Estudiante extends Persona {
    private int tipoEstudiante; // 1 a 4
    private double ingresoMensual;

    public Estudiante() {
        super();
        this.tipoEstudiante = 0;
        this.ingresoMensual = 0.0;
    }

    public int getTipoEstudiante() {
        return tipoEstudiante;
    }

    public void setTipoEstudiante(int tipo) {
        if (tipo >= 1 && tipo <= 4) {
            this.tipoEstudiante = tipo;
        } else {
            throw new IllegalArgumentException("Tipo de estudiante debe estar entre 1 y 4");
        }
    }

    public double getIngresoMensual() {
        return ingresoMensual;
    }

    public void setIngresoMensual(double ingreso) {
        if (ingreso >= 0) {
            this.ingresoMensual = ingreso;
        } else {
            throw new IllegalArgumentException("El ingreso mensual no puede ser negativo");
        }
    }

    public String getTipoEstudianteTexto() {
        return switch (tipoEstudiante) {
            case 1 -> "1 - Vive con sus padres";
            case 2 -> "2 - Renta vivienda";
            case 3 -> "3 - Trabaja y estudia";
            case 4 -> "4 - Ingresos variables / Becario";
            default -> "No registrado";
        };
    }

    @Override
    public String toString() {
        return super.toString() + "\nTipo: " + getTipoEstudianteTexto() +
               "\nIngreso mensual: $" + String.format("%.2f", ingresoMensual);
    }
}