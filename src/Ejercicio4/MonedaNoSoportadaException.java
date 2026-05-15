package Ejercicio4;

public class MonedaNoSoportadaException extends Exception{
    private String moneda;

    public MonedaNoSoportadaException(String mensaje, String moneda) {
        super(mensaje);
        this.moneda = moneda;
    }

    public String getMoneda() {
        return moneda;
    }
}
