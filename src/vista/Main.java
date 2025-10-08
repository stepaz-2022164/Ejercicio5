package vista;

import controlador.Planificador;
import modelo.Daemon;
import modelo.Proceso;
import modelo.ProcesoCPU;
import modelo.ProcesoIO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Planificador planificador = new Planificador();
        boolean ejecutando = true;

        // Agregar algunos procesos de ejemplo para demostración
        inicializarProcesosEjemplo(planificador);

        while (ejecutando) {
            SistemaOperativoView.mostrarMenuPrincipal();
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    agregarNuevoProceso(scanner, planificador);
                    break;
                case 2:
                    SistemaOperativoView.mostrarProcesos(planificador.getProcesos());
                    break;
                case 3:
                    ejecutarProcesoIndividual(scanner, planificador);
                    break;
                case 4:
                    planificador.ejecutarTodos();
                    break;
                case 5:
                    SistemaOperativoView.mostrarEstadisticas(planificador.obtenerEstadisticas());
                    break;
                case 6:
                    SistemaOperativoView.mostrarMensaje("\n¡Gracias por usar el Simulador de Sistema Operativo!");
                    ejecutando = false;
                    break;
                default:
                    SistemaOperativoView.mostrarError("Opción inválida. Intente nuevamente.");
            }

            if (ejecutando) {
                SistemaOperativoView.mostrarMensaje("\nPresione Enter para continuar...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    /**
     * Inicializa el sistema con algunos procesos de ejemplo
     */
    private static void inicializarProcesosEjemplo(Planificador planificador) {
        planificador.agregarProceso(new ProcesoCPU("GCC Compiler", "compilación", 85));
        planificador.agregarProceso(new ProcesoIO("MySQL Server", "disco", 5));
        planificador.agregarProceso(new Daemon("SystemLog", "log", 30));
    }

    /**
     * Permite al usuario agregar un nuevo proceso al sistema
     */
    private static void agregarNuevoProceso(Scanner scanner, Planificador planificador) {
        SistemaOperativoView.mostrarMenuAgregarProceso();
        int tipo = scanner.nextInt();
        scanner.nextLine();

        SistemaOperativoView.mostrarMensaje("Ingrese el nombre del proceso: ");
        String nombre = scanner.nextLine();

        Proceso nuevoProceso = null;

        switch (tipo) {
            case 1:
                SistemaOperativoView.mostrarMensaje("Tipo de carga (compilación/renderizado/cálculo): ");
                String tipoCarga = scanner.nextLine();
                SistemaOperativoView.mostrarMensaje("Porcentaje de carga CPU (0-100): ");
                int carga = scanner.nextInt();
                nuevoProceso = new ProcesoCPU(nombre, tipoCarga, carga);
                break;
            case 2:
                SistemaOperativoView.mostrarMensaje("Dispositivo I/O (disco/red/teclado/impresora): ");
                String dispositivo = scanner.nextLine();
                SistemaOperativoView.mostrarMensaje("Número de operaciones: ");
                int operaciones = scanner.nextInt();
                nuevoProceso = new ProcesoIO(nombre, dispositivo, operaciones);
                break;
            case 3:
                SistemaOperativoView.mostrarMensaje("Tipo de servicio (log/monitor/backup/antivirus): ");
                String servicio = scanner.nextLine();
                SistemaOperativoView.mostrarMensaje("Intervalo de ejecución (segundos): ");
                int intervalo = scanner.nextInt();
                nuevoProceso = new Daemon(nombre, servicio, intervalo);
                break;
            default:
                SistemaOperativoView.mostrarError("Tipo de proceso inválido.");
                return;
        }

        if (planificador.agregarProceso(nuevoProceso)) {
            SistemaOperativoView.mostrarMensaje("✓ Proceso agregado exitosamente con PID: " + nuevoProceso.getPid());
        } else {
            SistemaOperativoView.mostrarError("✗ Error al agregar el proceso.");
        }
    }

    /**
     * Ejecuta un proceso específico seleccionado por el usuario
     */
    private static void ejecutarProcesoIndividual(Scanner scanner, Planificador planificador) {
        if (planificador.cantidadProcesos() == 0) {
            SistemaOperativoView.mostrarError("No hay procesos registrados en el sistema.");
            return;
        }

        SistemaOperativoView.mostrarProcesos(planificador.getProcesos());
        int pid = SistemaOperativoView.solicitarPID();

        if (!planificador.ejecutarProceso(pid)) {
            SistemaOperativoView.mostrarError("No se encontró un proceso con PID: " + pid);
        }
    }
}