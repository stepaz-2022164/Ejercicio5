package modelo;

public class Daemon extends Proceso {
    private static final int TIEMPO_BASE = 1500; // 1.5 segundos base
    private String servicio;
    private boolean esPermanente;
    private int intervaloEjecucion; // en segundos

    /**
     * Constructor para daemon
     * @param nombre Nombre del daemon
     * @param servicio Tipo de servicio que brinda
     * @param intervalo Intervalo de ejecución en segundos
     */
    public Daemon(String nombre, String servicio, int intervalo) {
        super(nombre, 3); // Baja prioridad (procesos en background)
        this.servicio = servicio;
        this.intervaloEjecucion = intervalo;
        this.esPermanente = true;
        this.tiempoEjecucion = TIEMPO_BASE;
    }

    /**
     * Implementación de la ejecución del daemon
     */
    @Override
    public void ejecutar() {
        mensajeInicio();
        setEstado(EstadoProceso.EJECUTANDO);

        ejecutarServicio();

        // Los daemons generalmente no terminan, pero para la simulación sí
        setEstado(EstadoProceso.TERMINADO);
        mensajeFin();
    }

    /**
     * Mensaje al iniciar el daemon
     */
    @Override
    protected void mensajeInicio() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("  [DAEMON] Iniciando servicio: " + nombre);
        System.out.println("  PID: " + pid + " | Servicio: " + servicio);
        System.out.println("  Intervalo de ejecución: cada " + intervaloEjecucion + " segundos");
        System.out.println("  Modo: Segundo plano (background)");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    /**
     * Mensaje al finalizar el daemon
     */
    @Override
    protected void mensajeFin() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("  [DAEMON] ✓ Servicio ejecutado: " + nombre);
        System.out.println("  Próxima ejecución en " + intervaloEjecucion + " segundos");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    /**
     * Ejecuta el servicio específico del daemon
     */
    private void ejecutarServicio() {
        try {
            System.out.println("\n  [⚙] Ejecutando servicio de " + servicio + "...");

            // Simular diferentes tipos de servicios
            switch (servicio.toLowerCase()) {
                case "log":
                    System.out.println("  [📝] Registrando eventos del sistema...");
                    Thread.sleep(tiempoEjecucion / 2);
                    System.out.println("  [✓] 127 eventos registrados en /var/log/system.log");
                    break;

                case "monitor":
                    System.out.println("  [📊] Monitoreando recursos del sistema...");
                    Thread.sleep(tiempoEjecucion / 2);
                    System.out.println("  [✓] CPU: 45% | RAM: 62% | Disco: 71%");
                    break;

                case "backup":
                    System.out.println("  [💾] Realizando respaldo incremental...");
                    Thread.sleep(tiempoEjecucion / 2);
                    System.out.println("  [✓] 2.3 GB respaldados exitosamente");
                    break;

                case "antivirus":
                    System.out.println("  [🛡] Escaneando en busca de amenazas...");
                    Thread.sleep(tiempoEjecucion / 2);
                    System.out.println("  [✓] 1,523 archivos escaneados. Sin amenazas detectadas");
                    break;

                default:
                    System.out.println("  [⚡] Ejecutando servicio genérico...");
                    Thread.sleep(tiempoEjecucion / 2);
                    System.out.println("  [✓] Servicio completado");
            }

            Thread.sleep(tiempoEjecucion / 2);
            System.out.println("  [●] Daemon en espera hasta próxima ejecución");

        } catch (InterruptedException e) {
            System.out.println("  [!] Servicio interrumpido");
        }
    }

    // Getters
    public String getServicio() {
        return servicio;
    }

    public int getIntervaloEjecucion() {
        return intervaloEjecucion;
    }

    public boolean isPermanente() {
        return esPermanente;
    }

    @Override
    public String toString() {
        return String.format("PID: %d | %s | DAEMON-%s | Intervalo: %ds | %s",
                pid, nombre, servicio, intervaloEjecucion, estado);
    }
}
