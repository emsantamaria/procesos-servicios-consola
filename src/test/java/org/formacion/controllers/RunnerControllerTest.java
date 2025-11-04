package org.formacion.controllers;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import org.formacion.procesos.controllers.RunnerController;
import org.junit.jupiter.api.Test;

public class RunnerControllerTest {
    RunnerController rc=new RunnerController();

    @Test
    void menuConsolaTest(){
        String result=rc.menuConsola("pepe");
        assertTrue(result.equals("pepe"));
    }
  
    @Test
    void helpConsolaVacioTest(){
        boolean result=rc.helpConsola("");
        assertTrue(result);
    }

     @Test
    void helpConsolaTest(){
        boolean result=rc.helpConsola("goku");
        assertTrue(result);
    }
     @Test
    void helpComandVacioTest(){
        rc.helpComandos("");
    }
     @Test
    void helpComandNullTest(){
        rc.helpComandos(null);
    }
     @Test
    void helpComandPingTest(){
        rc.helpComandos("ping help");
    }
    @Test
    void helpComandList_dirTest(){
        rc.helpComandos("list_dir help");
    }
    @Test
    void helpComandDfirTest(){
        rc.helpComandos("dfir help");
    }
    
}
