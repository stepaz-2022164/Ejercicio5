package modelo;

public abstract class Proceso {
    protected int pid;
    protected String nombre;
    protected EstadoProceso estado;
    protected int tiempoEjecucion;
    protected int prioridad;

    /**
     * Constructor base para todos los procesos
     * @param nombre Nombre descriptivo del proceso
     * @param prioridad Nivel de prioridad (1-10)
     */
    protected Proceso(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = Math.min(Math.max(prioridad, 1), 10); // Limitar entre 1-10
        this.estado = EstadoProceso.LISTO;
    }

    /**
     * Método abstracto que define el comportamiento de ejecución
     * Debe ser implementado por cada tipo específico de proceso
     */
    public abstract void ejecutar();

    /**
     * Mensaje mostrado al iniciar la ejecución del proceso
     */
    protected abstract void mensajeInicio();

    /**
     * Mensaje mostrado al finalizar la ejecución del proceso
     */
    protected abstract void mensajeFin();

    /**
     * Muestra información detallada del proceso
     * @return String con la información del proceso
     */
    public String mostrarInfo() {
        return String.format("[PID: %d] %s | Estado: %s | Prioridad: %d | Tiempo: %dms",
                pid, nombre, estado, prioridad, tiempoEjecucion);
    }

    // Getters
    public int getPid() {
        return pid;
    }

    public String getNombre() {
        return nombre;
    }

    public EstadoProceso getEstado() {
        return estado;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public int getTiempoEjecucion() {
        return tiempoEjecucion;
    }

    // Setters protegidos
    public void setPid(int pid) {
        this.pid = pid;
    }

    protected void setEstado(EstadoProceso estado) {
        this.estado = estado;
    }

    /**
     * Representación en String del proceso
     * @return String formateado con información básica
     */
    @Override
    public String toString() {
        return String.format("PID: %d | %s | %s", pid, nombre, estado);
    }

    /**
     * Compara dos procesos por su PID
     * @param obj Objeto a comparar
     * @return true si tienen el mismo PID
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Proceso proceso = (Proceso) obj;
        return pid == proceso.pid;
    }

    /**
     * Genera un código hash basado en el PID
     * @return Código hash del proceso
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(pid);
    }
}
