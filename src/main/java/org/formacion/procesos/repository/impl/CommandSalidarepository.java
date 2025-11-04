package org.formacion.procesos.repository.impl;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.formacion.procesos.repository.interfaces.CommandSaverInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
/**
 * @author emsantamaria
 * @version 1.0.0
 * implementacion de CommandSaverInterface
 */
public class CommandSalidarepository implements CommandSaverInterface{
    String pathGuardar = "src/main/resources/procesosGuardados.txt";
    String pathTemporal = "src/main/resources/mis_procesos.txt";
    File file;
    File fileTemporal;
    List<String>resultadoComando;

@Autowired
    /**
     * Constructor de CommandSalidarepository
     */
    public CommandSalidarepository(){
        file=new File(pathGuardar);
        fileTemporal=new File(pathTemporal);
        resultadoComando=new ArrayList<>();
        if(!file.exists()){
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        readTemporal();
    }

    /**
     * Funcion que lee el archivo temporal donde se guarda el resultado del comando
     * @return Lista con las lineas del archivo temporal
     */
    public List<String> readTemporal(){   
        try {
            resultadoComando=new ArrayList<>();
            BufferedReader reader=new BufferedReader(new FileReader(fileTemporal));
            String line="";
            
            while ((line=reader.readLine())!=null) {
                resultadoComando.add(line);
                }
                reader.close();   
        } catch (IOException e) {
            System.out.println("mal");
            e.printStackTrace();
        }
        return resultadoComando;
    }

    /**
     * Funcion que escribe en el historial de comandos ejecutados
     * @param commmand Comando a guardar
     */
    public void writeInHistorial(String commmand){
        LocalDate date=LocalDate.now();
        resultadoComando=readTemporal();
        try {
            BufferedWriter writer=new BufferedWriter(new FileWriter(file,true));
            writer.newLine();
            writer.write(commmand+" "+date.toString());
            writer.newLine();
            for (String resultado : resultadoComando) {
                writer.write(resultado);
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("pedro");
            e.printStackTrace();
        }
    }

    
}
