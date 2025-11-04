package org.formacion.repository;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.formacion.procesos.repository.impl.CommandSalidarepository;
import org.junit.jupiter.api.Test;

public class CommandSalidaTest {
    CommandSalidarepository cSalidarepository=new CommandSalidarepository();
 String pathGuardar = "src/main/resources/procesosGuardados.txt";

    @Test
    void readTemporalInexistente(){
        File file=new File(pathGuardar);
        file.delete();
        List<String>list=cSalidarepository.readTemporal();
    }

}
