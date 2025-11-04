package org.formacion.services.impl.abstracta;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.assertj.core.util.Arrays;
import org.formacion.procesos.services.impl.abstractas.ComandoServiceAbstract;
import org.junit.jupiter.api.Test;

public class ComandoServiceTest {
    ComandoServiceAbstract cs=new ComandoServiceAbstract() {

        @Override
        public String decir(String[] command) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'decir'");
        }

        @Override
        public List<String> getComandos() {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'getComandos'");
        }
        
    };

    @Test
    void comprobarArrayinvalidoTest(){
        String[]array={""};
      boolean result=cs.comprobar(array, null);
        assertTrue(result);
    }

     @Test
    void comprobarNoEncontradoTest(){
        String[]array={"",""};
        List<String>list=new ArrayList<>();
        list.add(" i ");
      boolean result=cs.comprobar(array,list);
        assertFalse(result);
    }
     @Test
    void comprobarEncontradoTest(){
        String[]array={"i","i"};
        List<String>list=new ArrayList<>();
        list.add("i");
      boolean result=cs.comprobar(array,list);
        assertTrue(result);
    }
    @Test
    void comprobarConPathTest(){
        String[]array={"i","/"};
        List<String>list=new ArrayList<>();
        list.add("i");
      boolean result=cs.comprobar(array,list);
        assertTrue(result);
    }
}
