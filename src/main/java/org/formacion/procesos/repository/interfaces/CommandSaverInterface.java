package org.formacion.procesos.repository.interfaces;

import java.util.List;
/**
 * @author emsantamaria
 * @version 1.0.0
 */
public interface CommandSaverInterface {
    /**
     * Funcion que lee el archivo temporal donde se guarda el resultado del comando
     * @return Lista con las lineas del archivo temporal
     */
    public List<String> readTemporal();

    /**
     * Funcion que escribe en el historial de comandos ejecutados
     * @param commmand Comando a guardar
     */
    public void writeInHistorial(String commmand);
}
