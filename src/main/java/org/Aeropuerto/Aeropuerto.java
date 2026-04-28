package org.Aeropuerto;
import java.util.concurrent.Semaphore;

public class Aeropuerto extends Thread {
    static Semaphore checkIn = new Semaphore(3);
    static Semaphore embarque = new Semaphore(2);

    public String nombre;

    public Aeropuerto(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        try {
            System.out.println(nombre + " ha llegado al Aeropuerto.");

            // checkIn
            checkIn.acquire();
            System.out.println(nombre + " está haciendo el checkIn...");
            Thread.sleep(2000);
            System.out.println(nombre + " terminó con el checkIn.");
            checkIn.release();

            //embarque
            embarque.acquire();
            System.out.println(nombre + " está embarcando...");
            Thread.sleep(1500);
            System.out.println(nombre + " terminó de embarcar.");
            embarque.release();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            new Aeropuerto("Pasajero " + i).start();
        }
    }
}