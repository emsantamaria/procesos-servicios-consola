package org.formacion.procesos.services.impl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.formacion.procesos.services.impl.abstractas.ComandoServiceAbstract;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
/**
 * @author emsantamaria
 * @version 1.0.0
 * Extiende de ComandoServiceAbstract para el comando ls
 */
public class ComandoLsService extends ComandoServiceAbstract  {

/*
 * Lista de comandos nuevos y sus equivalentes oficiales
 */
final List<String> comandosOficiales=new ArrayList<>(Arrays.asList(
            "ls -l", "ls -la", "ls -h", "ls -R", "ls -t", "ls -S",
            "ls -r", "ls --color", "ls -1", "ls -F", "ls --full-time",
            "ls -la", "ls -l -a", "ls -lh", "ls -la -h", "ls -l -R",
            "ls -la -t", "ls -la -S", "ls -a -r", "ls -la --color",
            "ls -l -F", "ls --full-time -l", "ls -la --color",
            "ls -la -h -t", "ls -la -h -t -S", "ls -la -r --full-time"
        ));
final List<String> comandosNuevos=new ArrayList<>(List.of(
            "LL","LN",
            "AB","CD", "EF", "GH", "IJ",
            "KL", "MN", "OP", "QR", "ST",
            "UV", "WX", "YZ", "AC", "BD",
            "CE", "DF", "EG", "HI", "JK"));
    
    /**
     * Constructor de ComandoLsService
     */
@Autowired
    public ComandoLsService(){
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
 * Funcion que devuelve el comando real de ls
 * @param command Array con las partes del comando
 * @return String con el resultado del comando
 */
@Override
public String decir(String[] command) {
    if(command.length==1){
        return "ls";
    }
    if(command[1].contains("/")){
        return "ls";
   }
    int index=comandosNuevos.indexOf(command[1]);
    return comandosOficiales.get(index);
}
    
}
