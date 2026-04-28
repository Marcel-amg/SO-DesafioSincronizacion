package org.CentroVacunacion;
import java.util.concurrent.Semaphore;

public class CentroVacunacion extends Thread{
    // Este mutex me sirve para saber cuando están todos.
    static Semaphore mutex = new Semaphore(1);
    // Espera a ser 5
    static Semaphore espera3 = new Semaphore(0);
    // Coordinador permite entrada
    static Semaphore puedeEntrar = new Semaphore(0);
    // Coordinador permite salida
    static Semaphore puedeSalir = new Semaphore(0);
    // Estado de la sala
    static Semaphore salaVacia = new Semaphore(1);

    private static int contador = 0;


    // Hilo Paciente
    static class Paciente extends Thread {
        String nombre;
        public Paciente(String nombre){ this.nombre = nombre;}

        public void run(){
            try{
                System.out.println(nombre+ " llegó, está pronto para ingresar.");

                mutex.acquire();
                if(contador == 0){
                    // El primero de los 3 reserva la sala
                    salaVacia.acquire();
                }
                contador++;

                if(contador <= 3){
                    // Avisa al Supervisor que ya están los 3
                    espera3.release();
                }
                mutex.release();

                // Esperan a que el coordinador dé el OK
                puedeEntrar.acquire();
                System.out.println(nombre + " Se esta vacunando...");
                Thread.sleep(2000);
                System.out.println(nombre + " terminó de vacunarse.");

                // Esperan a que el Supervisor habilite la salida
                puedeSalir.acquire();
                System.out.println(nombre + " se retiró.");

                mutex.acquire();
                contador--;
                if(contador == 0){
                    System.out.println("--- Sala vacía ---");
                    salaVacia.release();
                }
                mutex.release();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    //Hilo Supervisor
    static class Supervisor extends Thread {
        public void run(){
            while (true){
                try {
                    // Espera a que el grupo de 3 esté listo
                    espera3.acquire();

                    System.out.println("Supervisor habilita la entrada...");
                    //Habilita la entrada a los 3
                    puedeEntrar.release(3);

                    Thread.sleep(2000);

                    System.out.println("Supervisor: Habilitando salida...");
                    // Habilita la salida de los 3
                    puedeSalir.release(3);

                    // Espera a que se vacíe antes de permitir otra reunión
                    salaVacia.acquire();
                    salaVacia.release();

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public static void main (String [] arg){
        new Supervisor().start();
        for (int i = 1; i < 7; i++) {
            new Paciente("Empleado " + i).start();
        }
    }
}
