package Ejercicio1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) { // corregido: debe ser String[] args
        Scanner sc = new Scanner(System.in);

        try {
            // 1. Solicitar número entero
            System.out.print("Ingrese un número entero: ");
            String entrada = sc.nextLine(); // se lee como String

            // 2. Intentar convertir a entero (puede lanzar NumberFormatException)
            int numero = Integer.parseInt(entrada);

            // 3. Validar división por cero
            if (numero == 0) {
                throw new ArithmeticException("División por cero");
            }

            // 4. Dividir 100 entre el número (ahora seguro)
            double resultado = 100.0 / numero;
            System.out.println("Resultado: " + resultado);

        } catch (ArithmeticException e) {
            // División por cero
            System.out.println("No se puede dividir por cero.");
        } catch (NumberFormatException e) {
            // Entrada no numérica
            System.out.println("Debe ingresar un número válido.");
        } finally {
            // Bloque finally siempre se ejecuta
            System.out.println("Programa finalizado correctamente.");
        }

        sc.close();
    }
}
