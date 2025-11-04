package org.formacion.procesos.services.interfaces;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
/**
 * @author emsantamaria
 * @version 1.0.0
 */
public interface ComandoInterface {
    @Autowired
    /**
     * Funcion que comprueba si el comando es correcto
     * @param command Array con las partes del comando
     * @param comandosNuevos Lista con los comandos nuevos
     * @return true si el comando es correcto, false en caso contrario
     */
    public  boolean comprobar(String[] command,List<String>comandosNuevos);

    /**
     * Funcion que devuelve el resultado del comando
     * @param command Array con las partes del comando
     * @return String con el resultado del comando
     */
    public abstract String decir(String[] command);

    /**
     * Funcion que devuelve la lista de comandos nuevos
     * @return Lista de comandos nuevos
     */
    public abstract List<String>getComandos();

}
