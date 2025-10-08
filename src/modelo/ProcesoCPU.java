package modelo;

public class ProcesoCPU extends Proceso {
    private static final int TIEMPO_BASE = 3000; // 3 segundos base
    private int cargaProcesamiento; // 0-100%
    private String tipoCarga;

    /**
     * Constructor para proceso de CPU
     * @param nombre Nombre del proceso
     * @param tipoCarga Tipo de carga (compilación, renderizado, cálculo)
     * @param cargaProcesamiento Porcentaje de carga (0-100)
     */
    public ProcesoCPU(String nombre, String tipoCarga, int cargaProcesamiento) {
        super(nombre, 8); // Alta prioridad por defecto
        this.tipoCarga = tipoCarga;
        this.cargaProcesamiento = Math.min(Math.max(cargaProcesamiento, 0), 100);
        // Tiempo proporcional a la carga
        this.tiempoEjecucion = TIEMPO_BASE + (cargaProcesamiento * 20);
    }

    /**
     * Implementación de la ejecución del proceso CPU
     */
    @Override
    public void ejecutar() {
        mensajeInicio();
        setEstado(EstadoProceso.EJECUTANDO);

        simularCarga();

        setEstado(EstadoProceso.TERMINADO);
        mensajeFin();
    }

    /**
     * Mensaje al iniciar el proceso CPU
     */
    @Override
    protected void mensajeInicio() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("  [CPU] Iniciando proceso: " + nombre);
        System.out.println("  PID: " + pid + " | Tipo: " + tipoCarga);
        System.out.println("  Carga de procesamiento: " + cargaProcesamiento + "%");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    /**
     * Mensaje al finalizar el proceso CPU
     */
    @Override
    protected void mensajeFin() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("  [CPU] ✓ Proceso completado: " + nombre);
        System.out.println("  Tiempo total de ejecución: " + tiempoEjecucion + "ms");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    /**
     * Simula la carga intensiva de CPU
     */
    private void simularCarga() {
        System.out.println("\n  [●●●●●●●●●●] Procesando " + tipoCarga + "...");

        try {
            // Simulación de procesamiento intensivo
            int pasos = 5;
            for (int i = 1; i <= pasos; i++) {
                Thread.sleep(tiempoEjecucion / pasos);
                int progreso = (i * 100) / pasos;
                System.out.print("  [" + "█".repeat(progreso/10) +
                        " ".repeat(10-progreso/10) + "] " + progreso + "%\r");
            }
            System.out.println("\n  [✓] Cálculos completados");

        } catch (InterruptedException e) {
            System.out.println("  [!] Proceso interrumpido");
        }
    }

    // Getters
    public int getCargaProcesamiento() {
        return cargaProcesamiento;
    }

    public String getTipoCarga() {
        return tipoCarga;
    }

    @Override
    public String toString() {
        return String.format("PID: %d | %s | CPU-%s | Carga: %d%% | %s",
                pid, nombre, tipoCarga, cargaProcesamiento, estado);
    }
}
