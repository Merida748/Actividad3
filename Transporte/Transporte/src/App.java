public class App {

    public static void main(String[] args) {

        Vehiculo v1 = new Vehiculo(
                "Volvo",
                "FH16",
                20000,
                "10/05/2020"
        );

        Viaje viaje1 = new Viaje(
                "Monterrey",
                "Av. Industrial 120",
                "01/03/2025",
                "05/03/2025",
                "Electrodomesticos",
                15000
        );

        Viaje viaje2 = new Viaje(
                "Guadalajara",
                "Calle Comercio 80",
                "10/03/2025",
                "12/03/2025",
                "Muebles",
                12000
        );

        v1.agregarViaje(viaje1);
        v1.agregarViaje(viaje2);

        v1.mostrarViajes();

        // cancelar viaje
        v1.eliminarViaje(viaje2);

        System.out.println("Después de cancelar un viaje:");

        v1.mostrarViajes();
    }
}