package org.formacion.services.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.formacion.procesos.services.impl.ComandoLsService;
import org.formacion.procesos.services.impl.ComandoPsService;
import org.junit.jupiter.api.Test;

public class CommandPsTest {
    ComandoPsService comandoPsService=new ComandoPsService();

    @Test
    void decirLConPathUno(){
        String[]array={"/","/"};
        assertEquals(comandoPsService.decir(array), "ps");
    }
    @Test
    void decirEncontradoUno(){
        String[]array={"/","Z"};
        assertEquals(comandoPsService.decir(array), "ps -a");
    }
}
