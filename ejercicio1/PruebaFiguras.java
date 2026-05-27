package ejercicio1;

public class PruebaFiguras {
    public static void main(String[] args) {
        Figura rectangulo = new Rectangulo(5, 10);
        Figura triangulo = new Triangulo(5, 10);

        System.out.println("--- Área del Rectángulo ---");
        rectangulo.mostrarArea();

        System.out.println("\n--- Área del Triángulo ---");
        triangulo.mostrarArea();
    }
}