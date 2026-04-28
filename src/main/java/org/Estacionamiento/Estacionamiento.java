package org.Estacionamiento;
import java.util.concurrent.Semaphore;

public class Estacionamiento extends Thread{
    static Semaphore lugares = new Semaphore(5); // Impresoras

    private String nombre;

    public Estacionamiento(String nombre){
        this.nombre = nombre;
    }

    public void usoLugares() throws InterruptedException{
        System.out.println(nombre + " ocupó el lugar...");
        Thread.sleep(3000);
    }

    @Override
    public void run() {
        try{
            System.out.println(getName() + " llegó.");

            lugares.acquire();

            try {
                usoLugares();
            } finally {
                System.out.println(getName() + " liberó el lugar.");
                lugares.release();
            }

            System.out.println(getName() + " se fue.");

        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }

    public static void main (String [] args){
        for (int i = 0; i <= 10; i++ ){
            new Estacionamiento("Auto: " + i).start();
        }
    }
}
