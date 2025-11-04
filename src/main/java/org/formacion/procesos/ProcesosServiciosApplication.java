package org.formacion.procesos;

import java.util.Optional;

import org.formacion.procesos.controllers.ConsolaController;
import org.formacion.procesos.controllers.RunnerController;
import org.formacion.procesos.domain.Procesos;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
/**
 * @author emsantamaria
 * @version 1.0.0
 * aplicacion principal de procesos servicios
 */
public class ProcesosServiciosApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProcesosServiciosApplication.class, args);
    }  
    @Bean
    /**
     * Funcion que inicia la consola al arrancar la aplicacion
     * @param procesos instancia de RunnerController para acceder al menu de consola
     * @param process instancia de Procesos para ejecutar los comandos
     * @return CommandLineRunner que inicia la consola
     */
    CommandLineRunner demo(RunnerController procesos,Procesos process) {
        return args -> {
            ConsolaController cc=new ConsolaController();
            cc.consola(procesos, process,null);
        };
    }
}