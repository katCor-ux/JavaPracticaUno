package vehiculos;

public class Moto extends Vehiculo {
    private boolean tieneCasco;

    public Moto(String marca, String modelo, boolean tieneCasco) {
        super(marca, modelo);
        this.tieneCasco = tieneCasco;
    }

    @Override
    public void acelerar() {
        System.out.println("La moto acelera rápidamente.");
        velocidad += 20;
    }

    public boolean getTieneCasco() {
        return tieneCasco;
    }

    public void setTieneCasco(boolean tieneCasco) {
        this.tieneCasco = tieneCasco;
    }
}
