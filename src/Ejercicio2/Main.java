package Ejercicio2;

public class Main {
    static void main() {
        try {
            Estudiante e1 = new Estudiante("Ana", 20, 8.5);
            e1.mostrarDatos();

            Estudiante e2 = new Estudiante("Luis", 35, 7.9);
            e2.mostrarDatos();

            // Este estudiante tiene edad inválida → lanza excepción
            Estudiante e3 = new Estudiante("Pedro", -5, 9.0);
            e3.mostrarDatos();

        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage() +
                    " | Edad ingresada: " + e.getEdadIngresada());
        }
    }
}
