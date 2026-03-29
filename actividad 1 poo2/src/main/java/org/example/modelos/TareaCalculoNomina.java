package org.example.modelos;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TareaCalculoNomina implements Runnable {

    private List<Empleado> empleados;

    public TareaCalculoNomina(List<Empleado> empleados) {
        this.empleados = empleados;
    }

    @Override
    public void run() {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        double[] totalNomina = {0};

        for (Empleado empleado : empleados) {
            executor.submit(() -> {
                double sueldo = empleado.calcularSueldo();
                synchronized (totalNomina) {
                    totalNomina[0] += sueldo;
                }
                System.out.println("Hilo " + Thread.currentThread().getName() +
                        ": Calculando sueldo de " + empleado.getNombre() +
                        " → $" + sueldo);
            });
        }

        executor.shutdown();
        try {
            executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(" Nómina total calculada: $" + totalNomina[0]);
    }
}