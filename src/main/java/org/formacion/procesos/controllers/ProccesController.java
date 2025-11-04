package org.formacion.procesos.controllers;

import org.formacion.procesos.domain.Procesos;
import org.formacion.procesos.services.impl.ComandoLsService;
import org.formacion.procesos.services.impl.ComandoPsService;
import org.formacion.procesos.services.impl.abstractas.ComandoServiceAbstract;
import org.springframework.beans.factory.annotation.Autowired;
/**
 * @author emsantamaria
 * @version 1.0.0
 */
public class ProccesController {
    @Autowired
    /**
     * Constructor de ProccesController
     */
    public ProccesController(){

    }
    /**
     * Funcion que separa el comando insertado en consola por espacios
     * @param command Comando completo
     * @return Array con las partes del comando
     */
    public String[] separar(String command){
        String[]commandArray={"","",""};
            if(command==null||command.isBlank()){
                return commandArray;
            }
        commandArray=command.split(" ");
        respetarDir(commandArray);
        return commandArray;
   }

   /**
    * Funcion que pone en mayusculas las partes del comando que no son rutas
    * @param array Array con las partes del comando
    * @return Array con las partes del comando adecuadamente formateadas
    */
   public String[] respetarDir(String[]array){
   for (int i = 0; i < array.length; i++) {
     if(!array[i].contains("/")){
        array[i]=array[i].toUpperCase();
     }
   }
    return array;
   }

   /**
    * Funcion que define la ruta del comando si es que hay una
    * @param array Array con las partes del comando
    * @param path Ruta del comando
    * @return Ruta del comando adecuadamente formateada
    */
   public String definirPath(String[]array,String path){
    for (int i = 0; i < array.length; i++) {
        if(array[i].contains("/")){
            path=" "+array[i];
            return path;
        }
    }
    return path;
   }
}
