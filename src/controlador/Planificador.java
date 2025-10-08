package controlador;

import modelo.*;

import java.util.ArrayList;

public class Planificador {
    private ArrayList<Proceso> procesos;
    private GeneradorPID generadorPID;
    private int procesosEjecutados;

    /**
     * Constructor que inicializa el planificador
     */
    public Planificador() {
        this.procesos = new ArrayList<>();
        this.generadorPID = new GeneradorPID();
        this.procesosEjecutados = 0;
    }

    /**
     * Agrega un proceso al sistema y le asigna un PID único
     * @param proceso Proceso a agregar
     * @return true si se agregó exitosamente, false en caso contrario
     */
    public boolean agregarProceso(Proceso proceso) {
        if (proceso == null) {
            return false;
        }

        // Asignar PID único
        int pid = generadorPID.generarPID();
        proceso.setPid(pid);

        // Agregar a la lista
        procesos.add(proceso);
        return true;
    }

    /**
     * Ejecuta un proceso específico por su PID de forma polimórfica
     * @param pid PID del proceso a ejecutar
     * @return true si se ejecutó exitosamente, false si no se encontró
     */
    public boolean ejecutarProceso(int pid) {
        Proceso proceso = buscarProceso(pid);

        if (proceso == null) {
            return false;
        }

        // Ejecución polimórfica - no importa el tipo específico
        proceso.ejecutar();
        procesosEjecutados++;

        return true;
    }

    /**
     * Ejecuta todos los procesos registrados de forma polimórfica
     */
    public void ejecutarTodos() {
        if (procesos.isEmpty()) {
            System.out.println("\n[!] No hay procesos registrados para ejecutar.");
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("  EJECUTANDO TODOS LOS PROCESOS DEL SISTEMA");
        System.out.println("  Total de procesos: " + procesos.size());
        System.out.println("=".repeat(60));

        // Ejecución polimórfica de todos los procesos
        for (Proceso proceso : procesos) {
            if (proceso.getEstado() != EstadoProceso.TERMINADO) {
                proceso.ejecutar();
                procesosEjecutados++;

                // Pequeña pausa entre procesos para legibilidad
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("[!] Ejecución interrumpida");
                }
            }
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("  ✓ TODOS LOS PROCESOS HAN SIDO EJECUTADOS");
        System.out.println("=".repeat(60));
    }

    /**
     * Muestra la lista de todos los procesos registrados
     */
    public void listarProcesos() {
        if (procesos.isEmpty()) {
            System.out.println("\n[!] No hay procesos registrados en el sistema.");
            return;
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.println("  LISTA DE PROCESOS REGISTRADOS");
        System.out.println("=".repeat(80));

        // Agrupar por tipo para mejor visualización
        ArrayList<Proceso> cpuProcs = new ArrayList<>();
        ArrayList<Proceso> ioProcs = new ArrayList<>();
        ArrayList<Proceso> daemons = new ArrayList<>();

        for (Proceso p : procesos) {
            if (p instanceof ProcesoCPU) {
                cpuProcs.add(p);
            } else if (p instanceof ProcesoIO) {
                ioProcs.add(p);
            } else if (p instanceof Daemon) {
                daemons.add(p);
            }
        }

        // Mostrar procesos CPU
        if (!cpuProcs.isEmpty()) {
            System.out.println("\n  [PROCESOS CPU] (" + cpuProcs.size() + ")");
            System.out.println("  " + "-".repeat(76));
            for (Proceso p : cpuProcs) {
                System.out.println("  " + p.toString());
            }
        }

        // Mostrar procesos I/O
        if (!ioProcs.isEmpty()) {
            System.out.println("\n  [PROCESOS I/O] (" + ioProcs.size() + ")");
            System.out.println("  " + "-".repeat(76));
            for (Proceso p : ioProcs) {
                System.out.println("  " + p.toString());
            }
        }

        // Mostrar daemons
        if (!daemons.isEmpty()) {
            System.out.println("\n  [DAEMONS] (" + daemons.size() + ")");
            System.out.println("  " + "-".repeat(76));
            for (Proceso p : daemons) {
                System.out.println("  " + p.toString());
            }
        }

        System.out.println("\n" + "=".repeat(80));
    }

    /**
     * Busca un proceso por su PID
     * @param pid PID del proceso a buscar
     * @return El proceso si se encuentra, null en caso contrario
     */
    public Proceso buscarProceso(int pid) {
        for (Proceso proceso : procesos) {
            if (proceso.getPid() == pid) {
                return proceso;
            }
        }
        return null;
    }

    /**
     * Obtiene estadísticas del sistema
     * @return String con las estadísticas formateadas
     */
    public String obtenerEstadisticas() {
        int totalProcesos = procesos.size();
        int procesosListos = 0;
        int procesosEjecutando = 0;
        int procesosBloqueados = 0;
        int procesosTerminados = 0;

        int cpuCount = 0;
        int ioCount = 0;
        int daemonCount = 0;

        for (Proceso p : procesos) {
            // Contar por estado
            switch (p.getEstado()) {
                case LISTO:
                    procesosListos++;
                    break;
                case EJECUTANDO:
                    procesosEjecutando++;
                    break;
                case BLOQUEADO:
                    procesosBloqueados++;
                    break;
                case TERMINADO:
                    procesosTerminados++;
                    break;
            }

            // Contar por tipo usando instanceof
            if (p instanceof ProcesoCPU) {
                cpuCount++;
            } else if (p instanceof ProcesoIO) {
                ioCount++;
            } else if (p instanceof Daemon) {
                daemonCount++;
            }
        }

        StringBuilder stats = new StringBuilder();
        stats.append("\n").append("=".repeat(60)).append("\n");
        stats.append("  ESTADÍSTICAS DEL SISTEMA\n");
        stats.append("=".repeat(60)).append("\n\n");

        stats.append("  RESUMEN GENERAL:\n");
        stats.append("  ").append("-".repeat(56)).append("\n");
        stats.append(String.format("  Total de procesos registrados: %d\n", totalProcesos));
        stats.append(String.format("  Total de procesos ejecutados:  %d\n", procesosEjecutados));
        stats.append(String.format("  PIDs activos en el sistema:     %d\n\n", generadorPID.cantidadPIDsActivos()));

        stats.append("  POR TIPO DE PROCESO:\n");
        stats.append("  ").append("-".repeat(56)).append("\n");
        stats.append(String.format("  Procesos CPU:    %d\n", cpuCount));
        stats.append(String.format("  Procesos I/O:    %d\n", ioCount));
        stats.append(String.format("  Daemons:         %d\n\n", daemonCount));

        stats.append("  POR ESTADO:\n");
        stats.append("  ").append("-".repeat(56)).append("\n");
        stats.append(String.format("  Listos:          %d\n", procesosListos));
        stats.append(String.format("  Ejecutando:      %d\n", procesosEjecutando));
        stats.append(String.format("  Bloqueados:      %d\n", procesosBloqueados));
        stats.append(String.format("  Terminados:      %d\n", procesosTerminados));

        stats.append("\n").append("=".repeat(60));

        return stats.toString();
    }

    /**
     * Obtiene la lista de procesos
     * @return ArrayList con todos los procesos
     */
    public ArrayList<Proceso> getProcesos() {
        return procesos;
    }

    /**
     * Obtiene la cantidad total de procesos registrados
     * @return Número de procesos
     */
    public int cantidadProcesos() {
        return procesos.size();
    }

    /**
     * Obtiene la cantidad de procesos ejecutados
     * @return Número de ejecuciones realizadas
     */
    public int getProcesosEjecutados() {
        return procesosEjecutados;
    }
}
