import java.util.concurrent.Callable;

import models.Results;

public class BenchMarking {

    public static Results medirTiempos(Callable<Void> funcion) {
        try {
            // Calcular tiempo de inicio
            long inicio = System.nanoTime();
            // Ejecutar la funcion
            funcion.call();
            // Calcular tiempo de fin
            long fin = System.nanoTime();
            // Calcular tiempo ejecucion
            long duracion = (fin - inicio) / 1000_000;
            Results results = new Results(duracion);
            return results;

        } catch (Exception e) {
            throw new RuntimeException("Error en la funcion");
            // System.out.println("Error en la funcion");// TODO: handle exception
            // return null;
        }
    }
}
