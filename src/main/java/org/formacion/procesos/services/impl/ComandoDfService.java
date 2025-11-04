package org.formacion.procesos.services.impl;

import java.util.Arrays;
import java.util.List;

import org.formacion.procesos.services.impl.abstractas.ComandoServiceAbstract;

/**
 * @author emsantamaria
 * @version 1.0.0
 * Extiende de ComandoServiceAbstract para el comando df
 */
public class ComandoDfService extends ComandoServiceAbstract {
    /*
     *Lista de comandos nuevos y sus equivalentes oficiales
     */
    final List<String>comandosNuevos=Arrays.asList("F","I","T","XT","X","A","TO","L","K","B");
    final List<String>comandosOficiales=Arrays.asList("df -h","df -a","df -T","df -t","df -x","df -i","df --total","df -l","df -k","df -B");
    /**
     * Constructor de ComandoDfService
     */
    public ComandoDfService(){
        super();
    }

    /**
     * Funcion que devuelve el comando real de df
     * @param command Array con las partes del comando
     * @return String con el resultado del comando
     */
    @Override
    public String decir(String[] command) {
        if(command.length==1){
        return "df";
    }
    if(command[1].contains("/")){
        return "df";
   }
    int index=comandosNuevos.indexOf(command[1]);
    return comandosOficiales.get(index);
    }

    /**
     * Funcion que devuelve la lista de comandos nuevos
     * @return Lista de comandos nuevos
     */
    @Override
    public List<String> getComandos() {
       return comandosNuevos;
    }
    
}
