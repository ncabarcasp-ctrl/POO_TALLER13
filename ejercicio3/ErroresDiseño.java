package ejercicio3;

// ---------------- INTERFACES ----------------

interface Corredor {

    void correr();
}

/*
 * ERROR INTENCIONAL:
 * La clase implementa la interfaz Corredor,
 * pero no implementa el método correr().
 */

// class Humano implements Corredor {
// }

/*
 * EXPLICACIÓN:
 * Toda clase que implemente una interfaz
 * debe proporcionar código para todos sus métodos.
 *
 * De lo contrario, Java genera un error de compilación.
 */


// ---------------- CLASES ABSTRACTAS ----------------

abstract class AnimalBase {

    /*
     * ERROR INTENCIONAL:
     * El modificador 'default' no puede utilizarse
     * dentro de clases abstractas.
     */

    // default void dormir() {
    //     System.out.println("Durmiendo...");
    // }

    /*
     * EXPLICACIÓN:
     * La palabra clave 'default' es exclusiva de las interfaces.
     *
     * En una clase abstracta, los métodos con implementación
     * simplemente se escriben normalmente.
     */

    public void descansar() {
        System.out.println("El animal está descansando.");
    }
}


// ---------------- CLASE PRINCIPAL ----------------

public class ErroresDiseño {

    public static void main(String[] args) {

        System.out.println(
            "Analiza los comentarios del código para comprender los errores."
        );
    }
}