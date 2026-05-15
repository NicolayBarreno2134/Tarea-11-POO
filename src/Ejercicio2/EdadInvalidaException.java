package Ejercicio2;

public class EdadInvalidaException extends Exception {
        private int edadIngresada;

        // Constructor con mensaje y atributo
        public EdadInvalidaException(String mensaje, int edadIngresada) {
            super(mensaje);
            this.edadIngresada = edadIngresada;
        }

        public int getEdadIngresada() {
            return edadIngresada;
        }
    }

