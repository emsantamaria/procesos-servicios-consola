package org.formacion.domain;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.formacion.procesos.controllers.ConsolaController;
import org.formacion.procesos.controllers.RunnerController;
import org.formacion.procesos.domain.Procesos;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ProcessTest {
   Procesos procesos=new Procesos();

    @Test
   void comandoCorrectoTest(){
    assertTrue(procesos.ejecutarComando("ls"));
   }

  @Test
  void commandPingTest(){
    boolean result=procesos.command("PING");
    assertTrue(result);
  }
  @Test
  void commandListTest(){
    boolean result=procesos.command("LIST_DIR");
    assertTrue(result);
  }

  @Test
  void commandDfirTest(){
    boolean result=procesos.command("DFIR");
    assertTrue(result);
  }
  @Test
  void commandPathTest(){
    boolean result=procesos.command("/");
    assertFalse(result);
  }
   @Test
  void commandNullTest(){
    boolean result=procesos.command("fgt");
    assertFalse(result);
  }

  @Test
  void ejecucionComandoInvalidoTest(){
    boolean result=procesos.command("LIST_DIR AAAaaa");
    assertFalse(result);
  }
}
