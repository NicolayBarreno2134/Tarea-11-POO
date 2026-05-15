package Ejercicio3;

public class ParteB {
    public void ejecutar() {
        double valorOriginal = 45.89;
        float valorFloat = (float) valorOriginal;   // double → float
        int valorInt = (int) valorOriginal;         // pierde decimales
        short valorShort = (short) valorOriginal;   // pierde decimales y rango limitado
        byte valorByte = (byte) valorOriginal;      // pierde decimales y rango muy limitado

        System.out.println("Parte B — Casting explícito:");
        System.out.println("Float="+valorFloat);
        System.out.println("Int="+valorInt);
        System.out.println("Short="+valorShort);
        System.out.println("Byte="+valorByte);
        System.out.println("Comentario: al convertir a int/short/byte se pierden los decimales; además short y byte pueden perder rango.");
        System.out.println("============================================");
    }
}
