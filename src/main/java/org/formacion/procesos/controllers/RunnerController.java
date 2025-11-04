package org.formacion.procesos.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.formacion.procesos.services.impl.ComandoLsService;
import org.formacion.procesos.services.impl.ComandoPsService;
import org.springframework.stereotype.Service;

@Service
/**
 * @author emsantamaria
 * @version 1.0.0
 */
public class RunnerController {
    /**
     * Funcion que muestra el menu de la consola
     * @return Comando insertado por el usuario
     */
    public String menuConsola(String opt) {
        Scanner scanner = new Scanner(System.in);
        String comando =opt;
        System.out.println("=== Lanzador de Procesos (CLI) Linux/Windows ===\n" +
                "Comandos:\n" +
                "  run PING \n" +
                "  run LIST_DIR \n" +
                "  run DFIR \n" +
                "  help | os | exit\n");
        if(opt==null){
                comando = scanner.nextLine();  
        }    
          return comando;      
    }

    /**
     * Funcion que muestra la pantalla de ayuda de la consola
     * @return true si se ha mostrado la ayuda correctamente
     */
    public boolean helpConsola(String opt) {
        System.out.println(
                "Escriba el comando y help para ver los subcomandos permitidos\n" +
                        "run PING HELP\n" +
                        "run LIST_DIR HELP\n" +
                        "run DFIR HELP\n"+
                        "press ENTER to go back");
        Scanner scanner = new Scanner(System.in);
        String sc=opt;
        if(opt==null){
            sc=scanner.nextLine();    
        }
        
        if(sc.equals("")){
                return true;
        }
        helpComandos(sc);
        return true;
        }

    /**
     * Funcion que muestra la ayuda de los comandos
     * @param comando Comando del que se quiere ver la ayuda
     */
    public void helpComandos(String comando){
        if(comando==null||comando.isBlank()){
            return;
        }
        List<String>commands= new ArrayList<>();
        switch (comando.toUpperCase()) {
                case "PING HELP"-> commands=  new ComandoPsService().getComandos();  
                case "LIST_DIR HELP"-> commands=new ComandoLsService().getComandos();  
                case "DFIR HELP"->commands=new ComandoLsService().getComandos();
                }
        String comandoPuro=comando.split(" ")[0];
        System.err.println("Comandos validos:\n");
                for (String string : commands) {
                     System.err.println(comandoPuro.toUpperCase()+" "+string);   
                     }
        }

}
