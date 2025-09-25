package vehiculos;

public class Main {
    public static void probarVehiculos() {
        // Crear array de vehículos
        Vehiculo[] vehiculos = new Vehiculo[3];
        vehiculos[0] = new Auto("Toyota", "Corolla", 4);
        vehiculos[1] = new Moto("Yamaha", "FZ", true);
        vehiculos[2] = new Camion("Volvo", "FH", 12000);

        System.out.println("=== DEMOSTRACIÓN DE POLIMORFISMO ===");
        for (Vehiculo v : vehiculos) {
            System.out.println("Marca: " + v.getMarca() + ", Modelo: " + v.getModelo() + ", Velocidad: " + v.getVelocidad());
            v.acelerar();
            System.out.println("Nueva velocidad: " + v.getVelocidad());
            System.out.println();
        }

        System.out.println("=== DEMOSTRACIÓN DE GETTERS Y SETTERS ===");
        // Demostrar uso de setters
        Auto auto = (Auto) vehiculos[0];
        System.out.println("Auto original - Puertas: " + auto.getNumeroPuertas());
        auto.setNumeroPuertas(2); // Convertir a auto deportivo
        auto.setMarca("Ferrari");
        auto.setModelo("488");
        System.out.println("Auto modificado - Marca: " + auto.getMarca() + ", Modelo: " + auto.getModelo() + ", Puertas: " + auto.getNumeroPuertas());

        Moto moto = (Moto) vehiculos[1];
        System.out.println("Moto - Tiene casco: " + moto.getTieneCasco());
        moto.setTieneCasco(false);
        moto.setVelocidad(50);
        System.out.println("Moto modificada - Tiene casco: " + moto.getTieneCasco() + ", Velocidad: " + moto.getVelocidad());

        Camion camion = (Camion) vehiculos[2];
        System.out.println("Camión - Capacidad original: " + camion.getCapacidadCarga() + " kg");
        camion.setCapacidadCarga(20000);
        System.out.println("Camión modificado - Nueva capacidad: " + camion.getCapacidadCarga() + " kg");
    }

    public static void main(String[] args) {
        probarVehiculos();
    }
}
