package org.formacion.procesos.domain;

import org.formacion.procesos.controllers.ProccesController;
import org.formacion.procesos.controllers.RunnerController;
import org.formacion.procesos.services.impl.ComandoDfService;
import org.formacion.procesos.services.impl.ComandoLsService;
import org.formacion.procesos.services.impl.ComandoPsService;
import org.formacion.procesos.services.impl.abstractas.ComandoServiceAbstract;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

@Component
/**
 * @author emsantamaria
 * @version 1.0.0
 */
public class Procesos {
    ProccesController pc=new ProccesController();
    RunnerController runnerService=new RunnerController();
    ComandoServiceAbstract cService;

    /**
     * Funcion que ejecuta el comando en el sistema operativo
     * @param command Comando a ejecutar
     * @return true si el comando se ha ejecutado correctamente, false en caso contrario
     */
     public boolean ejecutarComando(String command){
        try {
            Process process=new ProcessBuilder("sh", "-c", command+"> src/main/resources/mis_procesos.txt").start();
            process.waitFor();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
    
    /**
     * Funcion que ejecuta el comando pasado desde consola
     * @param command Comando a ejecutar
     * @return true si el comando se ha ejecutado correctamente, false en caso contrario
     * NOTA:(este metoodo debe pasar a ProccesController, arreglar el proximas versiones)
     */
    public boolean command(String command){
        String[]commandArray=pc.separar(command);
        String path="";
        path=pc.definirPath(commandArray, path);
        if(!comprobarDir(path)){
            return false;
        }
        switch (commandArray[0]) {
            case "PING"-> cService=new ComandoPsService();
            case "LIST_DIR"->cService=new ComandoLsService();
            case "DFIR"->cService=new ComandoDfService();
            case "HELP"->{return runnerService.helpConsola(null);}     
        }
        return ejecucion(commandArray, path);
    }
    
    /**
     * Funcion que compreaba si el comando es correcto y lo ejecuta
     * @param array Array con las partes del comando
     * @param path Ruta del comando
     * @return true si el comando se ha ejecutado correctamente, false en caso contrario
     */
    public boolean ejecucion(String[]array,String path){
        if(cService==null){
            return false;
        }
        if(cService.comprobar(array,cService.getComandos())){
            System.out.println(path);
                return ejecutarComando(cService.decir(array)+path);
            } 
        return false;
    }

    public boolean comprobarDir(String path){
        File file=new File(path);
        if(path.equals("")){
            return true;
        }
        return file.exists();
    }


 
}
