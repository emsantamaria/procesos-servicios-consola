package org.formacion.services.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.formacion.procesos.services.impl.ComandoLsService;
import org.junit.jupiter.api.Test;

public class CommandLsTest {
    ComandoLsService comandoLsService=new ComandoLsService();

    @Test
    void decirLConPathUno(){
        String[]array={"/","/"};
        assertEquals(comandoLsService.decir(array), "ls");
    }
    @Test
    void decirEncontradoUno(){
        String[]array={"/","LL"};
        assertEquals(comandoLsService.decir(array), "ls -l");
    }
}
