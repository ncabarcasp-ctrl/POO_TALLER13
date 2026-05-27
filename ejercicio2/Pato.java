package ejercicio2;

public class Pato implements Volador, Nadador {
    @Override
    public void volar() {
        System.out.println("El pato está volando hacia el sur.");
    }

    @Override
    public void nadar() {
        System.out.println("El pato está nadando pacíficamente en el estanque.");
    }
}