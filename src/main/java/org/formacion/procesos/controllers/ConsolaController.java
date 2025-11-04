package org.formacion.procesos.controllers;

import java.util.Optional;

import org.formacion.procesos.domain.Procesos;
import org.formacion.procesos.repository.impl.CommandSalidarepository;
import org.springframework.beans.factory.annotation.Autowired;
/**
 * @author emsantamaria
 * @version 1.0.0
 */
public class ConsolaController {
    @Autowired
/**
 * Constructor de ConsolaController
 */
public ConsolaController(){

}
    /**
     * Funcion que inicia la consola para ejecutar los procesos
     * Manteniendo al tanto al usuario del estado de los procesos
     * @param procesos instancia de RunnerController para acceder al menu de consola
     * @param process instancia de Procesos para ejecutar los comandos
     */
    public boolean consola(RunnerController procesos,Procesos process,String opt){
        String command="";
            System.out.println("Iniciando proceso al arrancar la aplicación...");
            while (!command.toUpperCase().equals("EXIT")) {
                String mensaje="Proceso finalizado.";
                command=procesos.menuConsola(opt);
                if(command.toUpperCase().equals("EXIT")){
                    System.out.println("Saliendo de consola");
                    return true;
                }
                if (!process.command(command)) {
                    mensaje="Proceso fallido.";
                    return false;
                }
                System.out.println(mensaje);
                guargarResultado(mensaje, command,opt);
                
            } 
            return true;
    }

    /**
     * Funcion que guarda en el historial los comandos ejecutados
     * Solo guarda el comando si el proceso ha finalizado correctamente
     * @param mensaje Mensaje de resultado del proceso
     * @param command Comando ejecutado
     */
    public void guargarResultado(String mensaje,String command,String opt){
        if(opt!=null){
            command="exit";
        }
        CommandSalidarepository commandRepository=new CommandSalidarepository();
        if(mensaje.equals("Proceso finalizado.")&&!command.toUpperCase().equals("HELP")){
            adecuarComando(command);
            commandRepository.writeInHistorial(command);
        }
    }

    /**
     * Funcion que adecua el comando para guardarlo en el historial
     * Poniendo en mayusculas las palabras que no son rutas
     * @param command Comando a adecuar
     * @return Comando adecuadamente formateado
     */
    public String adecuarComando(String command){
    String[] array=command.split(" ");
        for (int i = 0; i < array.length; i++) {
        if(!array[i].contains("/")){
        array[i]=array[i].toUpperCase();
            }
        }
    for (int i = 0; i < array.length; i++) {
        command+=array[i];
        command+=" ";
    }
    return command;
    }
}
