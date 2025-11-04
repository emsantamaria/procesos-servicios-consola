package org.formacion.controllers;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import org.formacion.procesos.controllers.ConsolaController;
import org.formacion.procesos.controllers.RunnerController;
import org.formacion.procesos.domain.Procesos;
import org.junit.jupiter.api.Test;

public class ConsolaControllerTest {
    ConsolaController cc=new ConsolaController();

    @Test
    void guardarResultadoNoValidoTest(){
      cc.guargarResultado("", "", null);
    }
    @Test
    void guardarResultadoValidoTest(){
      cc.guargarResultado("Proceso finalizado.", "", "null");
    }
}
