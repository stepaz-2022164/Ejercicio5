package vista;

import modelo.Proceso;

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaOperativoView {
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Muestra el menú principal del sistema
     */
    public static void mostrarMenuPrincipal() {
        limpiarPantalla();
        System.out.println("\n" + "╔" + "═".repeat(58) + "╗");
        System.out.println("║" + " ".repeat(10) + "SIMULADOR DE SISTEMA OPERATIVO" + " ".repeat(17) + "║");
        System.out.println("║" + " ".repeat(15) + "Gestión de Procesos" + " ".repeat(24) + "║");
        System.out.println("╚" + "═".repeat(58) + "╝");

        System.out.println("\n  ┌─────────────────────────────────────────────────────┐");
        System.out.println("  │  1. Agregar nuevo proceso                           │");
        System.out.println("  │  2. Listar todos los procesos                       │");
        System.out.println("  │  3. Ejecutar proceso específico                     │");
        System.out.println("  │  4. Ejecutar todos los procesos                     │");
        System.out.println("  │  5. Ver estadísticas del sistema                    │");
        System.out.println("  │  6. Salir                                           │");
        System.out.println("  └─────────────────────────────────────────────────────┘");

        System.out.print("\n  Seleccione una opción: ");
    }

    /**
     * Muestra el menú para agregar un nuevo proceso
     */
    public static void mostrarMenuAgregarProceso() {
        System.out.println("\n  ┌─────────────────────────────────────────────────────┐");
        System.out.println("  │            SELECCIONE TIPO DE PROCESO               │");
        System.out.println("  ├─────────────────────────────────────────────────────┤");
        System.out.println("  │  1. Proceso CPU (cálculo intensivo)                 │");
        System.out.println("  │  2. Proceso I/O (entrada/salida)                    │");
        System.out.println("  │  3. Daemon (servicio en segundo plano)              │");
        System.out.println("  └─────────────────────────────────────────────────────┘");
        System.out.print("\n  Tipo de proceso: ");
    }

    /**
     * Muestra la lista de procesos registrados
     * @param procesos Lista de procesos a mostrar
     */
    public static void mostrarProcesos(ArrayList<Proceso> procesos) {
        if (procesos.isEmpty()) {
            mostrarMensaje("\n[!] No hay procesos registrados en el sistema.");
            return;
        }

        System.out.println("\n" + "╔" + "═".repeat(78) + "╗");
        System.out.println("║" + " ".repeat(25) + "PROCESOS REGISTRADOS" + " ".repeat(33) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝");

        for (Proceso proceso : procesos) {
            System.out.println("  • " + proceso.toString());
        }

        System.out.println("\n  Total: " + procesos.size() + " proceso(s)");
    }

    /**
     * Muestra las estadísticas del sistema
     * @param estadisticas String con las estadísticas formateadas
     */
    public static void mostrarEstadisticas(String estadisticas) {
        System.out.println(estadisticas);
    }

    /**
     * Solicita al usuario ingresar un PID
     * @return PID ingresado por el usuario
     */
    public static int solicitarPID() {
        System.out.print("\n  Ingrese el PID del proceso a ejecutar: ");
        return scanner.nextInt();
    }

    /**
     * Muestra un mensaje general al usuario
     * @param mensaje Mensaje a mostrar
     */
    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    /**
     * Muestra un mensaje de error al usuario
     * @param error Mensaje de error
     */
    public static void mostrarError(String error) {
        System.out.println("\n  ⚠ ERROR: " + error);
    }

    /**
     * Muestra un mensaje de éxito al usuario
     * @param mensaje Mensaje de éxito
     */
    public static void mostrarExito(String mensaje) {
        System.out.println("\n  ✓ " + mensaje);
    }

    /**
     * "Limpia" la pantalla imprimiendo líneas en blanco
     * (Simulado, ya que no se puede usar comandos del sistema)
     */
    public static void limpiarPantalla() {
        System.out.println("\n\n\n");
    }

    /**
     * Muestra un separador visual
     */
    public static void mostrarSeparador() {
        System.out.println("\n" + "─".repeat(60) + "\n");
    }

    /**
     * Muestra el banner de bienvenida del sistema
     */
    public static void mostrarBanner() {
        System.out.println("\n\n");
        System.out.println("  ╔════════════════════════════════════════════════════════╗");
        System.out.println("  ║                                                        ║");
        System.out.println("  ║          SIMULADOR DE SISTEMA OPERATIVO                ║");
        System.out.println("  ║              Gestión de Procesos v1.0                  ║");
        System.out.println("  ║                                                        ║");
        System.out.println("  ║        Universidad del Valle de Guatemala              ║");
        System.out.println("  ║                   CC2008 - POO                         ║");
        System.out.println("  ║                                                        ║");
        System.out.println("  ╚════════════════════════════════════════════════════════╝");
        System.out.println("\n  Simulador que demuestra polimorfismo mediante");
        System.out.println("  la ejecución de diferentes tipos de procesos.\n");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            // Ignorar
        }
    }
}
