package Ejercicio3;

public class ParteA {
    public void ejecutar() {
        byte b = 10;
        short s = b;       // byte → short
        int i = s;         // short → int
        long l = i;        // int → long
        float f = l;       // long → float
        double d = f;      // float → double

        System.out.println("Parte A — Conversión implícita:");
        System.out.println("Valores:");
        System.out.println("B="+b);
        System.out.println("S="+s);
        System.out.println("I="+i);
        System.out.println("L="+l);
        System.out.println("F="+f);
        System.out.println("D="+d);
        System.out.println("==============");
    }
}
