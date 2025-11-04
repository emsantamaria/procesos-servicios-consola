package org.formacion.services.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.formacion.procesos.services.impl.ComandoDfService;
import org.junit.jupiter.api.Test;

public class ComandoDfTest {
    ComandoDfService comandoDfService=new ComandoDfService();

    @Test
    void decirLConPathUno(){
        String[]array={"/","/"};
        assertEquals(comandoDfService.decir(array), "df");
    }
    @Test
    void decirEncontradoUno(){
        String[]array={"/","F"};
        assertEquals(comandoDfService.decir(array), "df -h");
    }
}
