package org.formacion.controllers;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.formacion.procesos.controllers.ProccesController;
import org.junit.jupiter.api.Test;

public class ProccessControllerTest {
    ProccesController pc=new ProccesController();

    @Test
    void separarTestVacio(){
        String[]vacio=pc.separar("");
        for (String element : vacio) {
            assertTrue(element.equals(""));
        }
    }
    @Test
    void separarTestNulo(){
        String[]vacio=pc.separar(null);
        for (String element : vacio) {
            assertTrue(element.equals(""));
        }
    }
    @Test
    void separarCorrectoTest(){
        String[]vacio=pc.separar("null");
        for (String element : vacio) {
            assertFalse(element.equals(""));
        }
    }

    @Test
    void separarCorrectoConDirectorioTest(){
        String[]vacio=pc.separar("null/null");
        for (String element : vacio) {
            assertFalse(element.equals(""));
        }
    }

    @Test
    void definirPathTest(){
        String[]array=pc.separar("null /null");
        String vacio=pc.definirPath(array,"null");
        assertTrue(vacio.equals(" /null")); 
    }
    @Test
    void definirPathNovalidoTest(){
        String[]array=pc.separar("null null");
        String vacio=pc.definirPath(array,"null");
        assertTrue(vacio.equals("null")); 
    }
}
