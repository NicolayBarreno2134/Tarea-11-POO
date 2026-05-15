package Ejercicio3;

public class ParteD {
    public void ejecutar() {
        Perro miPerro = new Perro();
        Animal miAnimal = miPerro;
        miAnimal.hacerSonido();

        if (miAnimal instanceof Perro) {
            Perro perroCasteado = (Perro) miAnimal;
            perroCasteado.hacerSonido();
            perroCasteado.moverCola();
        }

        System.out.println("Parte D — Casting de objetos completado.");
        System.out.println("=================================");
    }
}
