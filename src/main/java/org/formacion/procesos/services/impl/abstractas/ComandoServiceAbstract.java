package org.formacion.procesos.services.impl.abstractas;

import java.io.File;
import java.util.List;

import org.formacion.procesos.services.interfaces.ComandoInterface;
import org.springframework.beans.factory.annotation.Autowired;
/**
 * @author emsantamaria
 * @version 1.0.0
 * implementacion abstracta de ComandoInterface
 */
public abstract class ComandoServiceAbstract implements ComandoInterface {
     @Autowired
     /**
      * Constructor de ComandoServiceAbstract
      */
    public ComandoServiceAbstract(){

    }

    /**
     * Funcion que comprueba si el comando es correcto
     * @param command Array con las partes del comando
     * @param comandosNuevos Lista con los comandos nuevos
     * @return true si el comando es correcto, false en caso contrario
     */
    public  boolean comprobar(String[] command,List<String>comandosNuevos){
        if(command.length>=2){
            if(comandosNuevos.contains(command[1])||command[1].contains("/")){
                return true;
            }
            return false;
        }
        return true;
    };

    public abstract String decir(String[] command);

    public abstract List<String>getComandos();


}
