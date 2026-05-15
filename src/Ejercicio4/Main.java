package Ejercicio4;
import java.util.Scanner;
public class Main {
    // Método convertir con manejo de excepción personalizada
    public static double convertir(String monedaOrigen, String monedaDestino, double cantidad)
            throws MonedaNoSoportadaException {

        double tasa = 0.0;

        // Tasas hardcodeadas: 1 USD = 0.90 EUR, 1 EUR = 1.11 USD
        if (monedaOrigen.equalsIgnoreCase("USD") && monedaDestino.equalsIgnoreCase("EUR")) {
            tasa = 0.90;
        } else if (monedaOrigen.equalsIgnoreCase("EUR") && monedaDestino.equalsIgnoreCase("USD")) {
            tasa = 1.11;
        } else {
            throw new MonedaNoSoportadaException("Moneda no soportada", monedaOrigen + " o " + monedaDestino);
        }

        return cantidad * tasa;
    }

    public static void main() {
        Scanner sc = new Scanner(System.in);

        try {
            // Leer cantidad como String
            System.out.print("Ingrese la cantidad a convertir: ");
            String entradaCantidad = sc.nextLine();

            // Convertir a double con manejo de NumberFormatException
            double cantidad = Double.parseDouble(entradaCantidad);

            System.out.print("Ingrese moneda origen (USD/EUR): ");
            String origen = sc.nextLine();

            System.out.print("Ingrese moneda destino (USD/EUR): ");
            String destino = sc.nextLine();

            // Intentar conversión
            double resultado = convertir(origen, destino, cantidad);

            // Imprimir con 2 decimales
            System.out.println("Resultado: " + String.format("%.2f", resultado) + " " + destino);

        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido.");
        } catch (MonedaNoSoportadaException e) {
            System.out.println("Error: " + e.getMessage() + " → " + e.getMoneda());
        } finally {
            System.out.println("Programa finalizado correctamente.");
        }

        sc.close();
    }
}
