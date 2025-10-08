package modelo;

public enum EstadoProceso {
    /**
     * Proceso está listo para ejecutarse
     */
    LISTO("Listo"),

    /**
     * Proceso actualmente en ejecución
     */
    EJECUTANDO("Ejecutando"),

    /**
     * Proceso bloqueado esperando recurso
     */
    BLOQUEADO("Bloqueado"),

    /**
     * Proceso ha completado su ejecución
     */
    TERMINADO("Terminado");

    private final String descripcion;

    /**
     * Constructor de la enumeración
     * @param descripcion Descripción legible del estado
     */
    EstadoProceso(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la descripción del estado
     * @return Descripción legible del estado
     */
    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
