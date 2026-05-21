package presentacion;

import dominio.*;
import java.util.Scanner;

public class Menu {
    private static final int ANCHO = 70;
    private static Scanner sc = new Scanner(System.in);
    private GestorFinanciero gestor;

    public Menu() {
        this.gestor = new GestorFinanciero();
    }

    public void iniciar() {
        int opcion;
        do {
            limpiarPantalla();
            imprimirEncabezado("Menú Principal", "EL COLCHÓN DEL ESTUDIHAMBRE");
            System.out.println(" 1. M01 Gestión de Perfil");
            System.out.println(" 2. M02 Gestión de Ingresos");
            System.out.println(" 3. M03 Gestión de Gastos");
            System.out.println(" 4. M04 Control y Análisis Financiero");
            System.out.println(" 5. M05 Simulador de Ahorro");
            System.out.println(" 6. M06 Reporte de Proyecciones (Polimorfismo)");
            System.out.println(" 0. Salir");
            imprimirLinea();

            opcion = leerEnteroRango("Seleccione una opción:", 0, 6);

            switch (opcion) {
                case 1 -> submenuPerfil();
                case 2 -> submenuIngresos();
                case 3 -> submenuGastos();
                case 4 -> submenuAnalisis();
                case 5 -> submenuAhorro();
                case 6 -> generarReportePolimorfismo();
                case 0 -> {
                    System.out.print("¿Estás seguro de salir? [S/N]: ");
                    if (interpretarConfirmacion(sc.nextLine())) {
                        System.out.println("\n¡Gracias por usar El colchón del estudihambre!");
                        return;
                    }
                }
            }
        } while (true);
    }

    // ==================== MÉTODOS AUXILIARES ====================
    private boolean interpretarConfirmacion(String entrada) {
        String s = entrada.trim().toLowerCase();
        return s.equals("s") || s.equals("si") || s.equals("sí");
    }

    private Integer leerEnteroRango(String prompt, int min, int max) {
        while (true) {
            if (!prompt.isEmpty()) System.out.println(prompt);
            System.out.print("> ");
            try {
                int num = Integer.parseInt(sc.nextLine().trim());
                if (num >= min && num <= max) return num;
                System.out.println("[ERROR] Opción fuera de rango (" + min + "-" + max + ")");
            } catch (Exception e) {
                System.out.println("[ERROR] Debe ingresar un número válido");
            }
        }
    }

    private double leerMonto(String concepto) {
        while (true) {
            System.out.print("Ingrese " + concepto + ": $");
            try {
                double m1 = Double.parseDouble(sc.nextLine());
                System.out.print("Confirme el monto: $");
                double m2 = Double.parseDouble(sc.nextLine());
                if (m1 == m2 && m1 > 0) return m1;
                System.out.println("[ERROR] Los montos no coinciden o son inválidos");
            } catch (Exception e) {
                System.out.println("[ERROR] Valor numérico inválido");
            }
        }
    }

    private void imprimirEncabezado(String breadcrumb, String titulo) {
        System.out.println("=".repeat(ANCHO));
        System.out.println(" " + breadcrumb + " | " + titulo);
        System.out.println("-".repeat(ANCHO));
    }

    private void imprimirLinea() {
        System.out.println("-".repeat(ANCHO));
    }

    private void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void pausar() {
        System.out.print("\nPresiona ENTER para continuar...");
        sc.nextLine();
    }

    // ==================== SUBMENÚS ====================
    private void submenuPerfil() {
        limpiarPantalla();
        imprimirEncabezado("M01", "Gestión de Perfil");
        System.out.println("1. Registrar perfil");
        System.out.println("2. Ver perfil");
        System.out.println("0. Volver");
        imprimirLinea();

        int op = leerEnteroRango("Opción:", 0, 2);
        if (op == 1) {
            System.out.println("\nSeleccione su tipo de estudiante:");
            System.out.println("1. Vive con sus padres");
            System.out.println("2. Renta vivienda");
            System.out.println("3. Trabaja y estudia");
            System.out.println("4. Ingresos variables / Becario");
            int tipo = leerEnteroRango("Ingrese el número:", 1, 4);
            double ingreso = leerMonto("ingreso mensual estimado");
            
            gestor.registrarPerfil(tipo, ingreso);
            System.out.println("\n[OK] Perfil registrado correctamente");
        } 
        else if (op == 2) {
            System.out.println("\n" + gestor.getEstudiante());
        }
        pausar();
    }

    private void submenuIngresos() {
        limpiarPantalla();
        imprimirEncabezado("M02", "Gestión de Ingresos");
        System.out.println("1. Cambiar ingreso mensual");
        System.out.println("2. Ver ingreso actual");
        System.out.println("0. Volver");
        imprimirLinea();

        int op = leerEnteroRango("Opción:", 0, 2);
        if (op == 1) {
            double nuevo = leerMonto("nuevo ingreso mensual");
            gestor.getEstudiante().setIngresoMensual(nuevo);
            System.out.println("[OK] Ingreso actualizado");
        } else if (op == 2) {
            System.out.println("Ingreso mensual actual: $" + gestor.getEstudiante().getIngresoMensual());
        }
        pausar();
    }

    private void submenuGastos() {
        limpiarPantalla();
        imprimirEncabezado("M03", "Gestión de Gastos");
        System.out.println("1. Gasto Fijo     2. Gasto Variable");
        System.out.println("3. Gasto Hormiga  4. Ver todos");
        System.out.println("5. Eliminar último   0. Volver");
        imprimirLinea();

        int op = leerEnteroRango("Opción:", 0, 5);
        if (op >= 1 && op <= 3) {
            System.out.print("Descripción: ");
            String desc = sc.nextLine().trim();
            if (desc.isEmpty()) {
                System.out.println("[ERROR] La descripción no puede estar vacía");
                pausar();
                return;
            }
            double monto = leerMonto("monto del gasto");
            gestor.agregarGasto(op, desc, monto);
            System.out.println("[OK] Gasto registrado correctamente");
        } 
        else if (op == 4) {
            System.out.println("\nGastos Fijos: " + gestor.getGastosFijos());
            System.out.println("Gastos Variables: " + gestor.getGastosVariables());
            System.out.println("Gastos Hormiga: " + gestor.getGastosHormiga());
        } 
        else if (op == 5) {
            gestor.eliminarUltimoGasto();
            System.out.println("[OK] Último gasto eliminado");
        }
        pausar();
    }

    private void submenuAnalisis() {
        limpiarPantalla();
        imprimirEncabezado("M04", "Análisis Financiero");
        double totalG = gestor.calcularTotalGastos();
        double ingreso = gestor.getEstudiante().getIngresoMensual();
        double balance = ingreso - totalG;
        double porc = ingreso > 0 ? (totalG / ingreso) * 100 : 0;

        System.out.println("Ingreso mensual: $" + String.format("%.2f", ingreso));
        System.out.println("Total de gastos: $" + String.format("%.2f", totalG));
        System.out.println("Balance: $" + String.format("%.2f", balance));
        System.out.println("Porcentaje gastado: " + String.format("%.1f", porc) + "%");

        if (porc > 80) System.out.println("\n¡ALERTA ROJA! Estás gastando más del 80% de tus ingresos");
        else if (porc > 60) System.out.println("\nRiesgo medio - Reduce gastos hormiga");
        else System.out.println("\n¡Buen control financiero!");

        pausar();
    }

    private void submenuAhorro() {
        limpiarPantalla();
        imprimirEncabezado("M05", "Simulador de Ahorro");
        System.out.print("Porcentaje de gastos hormiga a reducir (10-50): ");
        Integer por = leerEnteroRango("", 10, 50);
        if (por != null) {
            double totalH = gestor.getGastosHormiga().stream()
                               .mapToDouble(Gasto::getMonto).sum();
            double ahorro = totalH * por / 100.0;
            System.out.println("\n[OK] Podrías ahorrar aproximadamente $" + String.format("%.2f", ahorro));
        }
        pausar();
    }

    // ==================== NUEVO: REPORTE DE POLIMORFISMO ====================
    private void generarReportePolimorfismo() {
        limpiarPantalla();
        imprimirEncabezado("M06", "Reporte de Proyecciones (Polimorfismo)");

        System.out.printf("%-15s | %-15s | %-12s | %-12s\n", "TIPO CLASE", "DESCRIPCIÓN", "MONTO BASE", "PROYECCIÓN");
        imprimirLinea();

        // 1. Declarar un arreglo del tipo de la clase base
        int totalGastos = gestor.getGastosFijos().size() + gestor.getGastosVariables().size() + gestor.getGastosHormiga().size();
        Gasto[] todosLosGastos = new Gasto[totalGastos];
        
        // 2. Asignarle objetos de distintas subclases
        int index = 0;
        for (Gasto g : gestor.getGastosFijos()) todosLosGastos[index++] = g;
        for (Gasto g : gestor.getGastosVariables()) todosLosGastos[index++] = g;
        for (Gasto g : gestor.getGastosHormiga()) todosLosGastos[index++] = g;

        double totalProyectado = 0;

        // 3. Recorrer el arreglo invocando el método sobrescrito (Polimorfismo dinámico)
        for (Gasto g : todosLosGastos) {
            String tipoClase = g.getClass().getSimpleName();
            double proyeccion = g.calcularProyeccion(); // Aquí el comportamiento cambia según la subclase
            totalProyectado += proyeccion;

            // 4. Imprimir en pantalla en formato tabla
            System.out.printf("%-15s | %-15s | $%-11.2f | $%-11.2f\n", tipoClase, g.getDescripcion(), g.getMonto(), proyeccion);
        }
        imprimirLinea();
        System.out.printf("%-47s $%-11.2f\n", "TOTAL ACUMULADO PROYECTADO:", totalProyectado);
        pausar();
    }
}