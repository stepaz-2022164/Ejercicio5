package modelo;

public class ProcesoIO extends Proceso {
    private static final int TIEMPO_BASE = 2000; // 2 segundos base
    private String dispositivoIO;
    private int tiempoBloqueo;
    private int operacionesPendientes;

    /**
     * Constructor para proceso de I/O
     * @param nombre Nombre del proceso
     * @param dispositivoIO Dispositivo con el que interactúa
     * @param operaciones Número de operaciones de I/O
     */
    public ProcesoIO(String nombre, String dispositivoIO, int operaciones) {
        super(nombre, 5); // Prioridad media
        this.dispositivoIO = dispositivoIO;
        this.operacionesPendientes = operaciones;
        this.tiempoBloqueo = 500 * operaciones; // 500ms por operación
        this.tiempoEjecucion = TIEMPO_BASE + tiempoBloqueo;
    }

    /**
     * Implementación de la ejecución del proceso I/O
     */
    @Override
    public void ejecutar() {
        mensajeInicio();
        setEstado(EstadoProceso.EJECUTANDO);

        procesarOperaciones();

        setEstado(EstadoProceso.TERMINADO);
        mensajeFin();
    }

    /**
     * Mensaje al iniciar el proceso I/O
     */
    @Override
    protected void mensajeInicio() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("  [I/O] Iniciando proceso: " + nombre);
        System.out.println("  PID: " + pid + " | Dispositivo: " + dispositivoIO);
        System.out.println("  Operaciones pendientes: " + operacionesPendientes);
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    /**
     * Mensaje al finalizar el proceso I/O
     */
    @Override
    protected void mensajeFin() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("  [I/O] ✓ Proceso completado: " + nombre);
        System.out.println("  Todas las operaciones con " + dispositivoIO + " finalizadas");
        System.out.println("  Tiempo total: " + tiempoEjecucion + "ms");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    /**
     * Procesa las operaciones de I/O, alternando entre ejecución y bloqueo
     */
    private void procesarOperaciones() {
        try {
            for (int i = 1; i <= operacionesPendientes; i++) {
                System.out.println("\n  [" + i + "/" + operacionesPendientes + "] Solicitando acceso a " + dispositivoIO + "...");

                // Simular bloqueo esperando dispositivo
                setEstado(EstadoProceso.BLOQUEADO);
                simularBloqueo();

                // Reanudar ejecución
                setEstado(EstadoProceso.EJECUTANDO);
                System.out.println("  [✓] Operación " + i + " completada");

                Thread.sleep(200); // Pequeña pausa entre operaciones
            }

        } catch (InterruptedException e) {
            System.out.println("  [!] Proceso interrumpido");
        }
    }

    /**
     * Simula el tiempo de bloqueo esperando el dispositivo I/O
     */
    private void simularBloqueo() {
        System.out.print("  [⏳] Esperando respuesta del dispositivo");

        try {
            int puntos = 3;
            for (int i = 0; i < puntos; i++) {
                Thread.sleep(tiempoBloqueo / (operacionesPendientes * puntos));
                System.out.print(".");
            }
            System.out.println(" [Desbloqueado]");

        } catch (InterruptedException e) {
            System.out.println(" [Interrumpido]");
        }
    }

    // Getters
    public String getDispositivoIO() {
        return dispositivoIO;
    }

    public int getOperacionesPendientes() {
        return operacionesPendientes;
    }

    @Override
    public String toString() {
        return String.format("PID: %d | %s | I/O-%s | Ops: %d | %s",
                pid, nombre, dispositivoIO, operacionesPendientes, estado);
    }
}
