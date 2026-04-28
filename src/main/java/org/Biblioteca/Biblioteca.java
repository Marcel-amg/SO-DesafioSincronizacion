package org.Biblioteca;
import org.Estacionamiento.Estacionamiento;

import java.util.concurrent.Semaphore;

public class Biblioteca extends Thread{
    static Semaphore computadoras = new Semaphore(5); // Impresoras

    private String nombre;

    public Biblioteca(String nombre){
        this.nombre = nombre;
    }

    public void usoComputadora() throws InterruptedException{
        System.out.println(nombre + " Esta usando la computadora...");
        Thread.sleep(3000);
    }

    @Override
    public void run() {
        try{
            System.out.println(getName() + " llegó.");

            computadoras.acquire();

            try {
                usoComputadora();
            } finally {
                System.out.println(getName() + " terminó y liberó la computadora.");
                computadoras.release();
            }

            System.out.println(getName() + " se fue.");

        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }

    public static void main (String [] args){
        for (int i = 0; i <= 10; i++ ){
            new Estacionamiento("Estudiante " + i).start();
        }
    }
}
