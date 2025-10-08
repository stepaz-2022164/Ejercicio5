package modelo;

import java.util.HashSet;

public class GeneradorPID {
    private int proximoPID;
    private HashSet<Integer> pidsUsados;

    /**
     * Constructor que inicializa el generador de PIDs
     * Los PIDs comienzan desde 1000 (similar a sistemas Unix/Linux)
     */
    public GeneradorPID() {
        this.proximoPID = 1000;
        this.pidsUsados = new HashSet<>();
    }

    /**
     * Genera un nuevo PID único
     * @return Un PID único no utilizado previamente
     */
    public int generarPID() {
        int nuevoPID = proximoPID;
        pidsUsados.add(nuevoPID);
        proximoPID++;
        return nuevoPID;
    }

    /**
     * Libera un PID para que pueda ser reutilizado
     * @param pid PID a liberar
     */
    public void liberarPID(int pid) {
        pidsUsados.remove(pid);
    }

    /**
     * Verifica si un PID está actualmente en uso
     * @param pid PID a verificar
     * @return true si el PID está en uso, false en caso contrario
     */
    public boolean esPIDValido(int pid) {
        return pidsUsados.contains(pid);
    }

    /**
     * Obtiene la cantidad de PIDs actualmente en uso
     * @return Número de PIDs activos
     */
    public int cantidadPIDsActivos() {
        return pidsUsados.size();
    }

    /**
     * Reinicia el generador de PIDs
     */
    public void reiniciar() {
        proximoPID = 1000;
        pidsUsados.clear();
    }
}
