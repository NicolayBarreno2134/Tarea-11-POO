package Ejercicio3;

public class ParteC {
    public void ejecutar() {
        String strInt = "2024";
        String strDouble = "98.6";
        String strBoolean = "false";

        int convertidoInt = Integer.parseInt(strInt);
        double convertidoDouble = Double.parseDouble(strDouble);
        boolean convertidoBoolean = Boolean.parseBoolean(strBoolean);

        // Convertir de vuelta a String con 3 métodos diferentes
        String str1 = String.valueOf(convertidoInt);
        String str2 = Integer.toString(convertidoInt);
        String str3 = "" + convertidoInt;

        System.out.println("Parte C — Conversión con Strings:");
        System.out.println("Int="+convertidoInt);
        System.out.println("Double="+convertidoDouble);
        System.out.println("Boolean="+convertidoBoolean);
        System.out.println("Conversión tipos → String con 3 métodos: " + str1 + ", " + str2 + ", " + str3);
        System.out.println("===============================");
    }
}
