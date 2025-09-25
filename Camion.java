package vehiculos;

public class Camion extends Vehiculo {
    private float capacidadCarga;

    public Camion(String marca, String modelo, float capacidadCarga) {
        super(marca, modelo);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public void acelerar() {
        System.out.println("El camión acelera lentamente.");
        velocidad += 5;
    }

    public float getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(float capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }
}
