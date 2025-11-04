package org.formacion.procesos.services.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.formacion.procesos.services.impl.abstractas.ComandoServiceAbstract;
import org.springframework.beans.factory.annotation.Autowired;
/**
 * @author emsantamaria
 * @version 1.0.0
 * Extiende de ComandoServiceAbstract para el comando ps
 */
public class ComandoPsService extends ComandoServiceAbstract{

/*
 *Lista de comandos nuevos y sus equivalentes oficiales 
 */
final List<String> comandosOficiales=new ArrayList<>(Arrays.asList(
            "ps -a", "ps -xa", "ps -l", "ps -u", "ps aux", "ps -ef",
            "ps -eo pid,ppid,cmd", "ps -o pid,ppid,cmd --sort=pid",
            "ps -C <command>", "ps --ppid <ppid>", "ps -p <pid>",
            "ps --forest", "ps -e", "ps -A", "ps -x","ps -f"
        ));
final List<String> comandosNuevos=new ArrayList<>(List.of(
            "Z","-Z",
            "AZ", "BY", "CX", "DW", "EV",
            "FU", "GT", "HS", "IR", "JQ",
            "KP", "LO", "MN", "OP", "QR",
            "ST", "UV", "WX", "YZ", "AB"));
    /** 
     * Constructor de ComandoPsService
     */
    @Autowired
    public ComandoPsService(){
        super();
    }

    /**
     * Funcion que devuelve la lista de comandos nuevos
     * @return Lista de comandos nuevos
     */
    @Override
    public List<String>getComandos(){
        return comandosNuevos;
    }
    
    /**
     * Funcion que devuelve el comando real de ps
     * @param command Array con las partes del comando
     * @return String con el resultado del comando
     */
    @Override
    public String decir(String[] command) {
        if(command.length==1){
            return "ps";
        }
        if(command[1].contains("/")){
        return "ps";
        }    
      int index=comandosNuevos.indexOf(command[1]);
      return comandosOficiales.get(index);
    }

}
