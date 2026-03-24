public class App {

    public static void main(String[] args) {

        Vehiculo v1 = new Vehiculo(
                "Volvo",
                "FH16",
                20000,
                "2020-05-10"
        );

        Viaje viaje1 = new Viaje(
                "Monterrey",
                "Av. Industrial 120",
                "2025-03-01",
                "2025-03-05",
                "Electrodomesticos",
                15000
        );

        Viaje viaje2 = new Viaje(
                "Guadalajara",
                "Calle Comercio 80",
                "2025-03-10",
                "2025-03-12",
                "Muebles",
                12000
        );

        v1.agregarViaje(viaje1);
        v1.agregarViaje(viaje2);

        System.out.println("Vehiculo: " + v1.getMarca());
        System.out.println("Carga máxima: " + v1.getCargaMaxima());

        for (Viaje v : v1.getViajes()) {
            System.out.println("Destino: " + v.getCiudadDestino());
            System.out.println("Direccion: " + v.getDireccion());
            System.out.println("Fecha viaje: " + v.getFechaViaje());
            System.out.println("Monto: " + v.getMontoViaje());
            System.out.println("----------------------");
        }

        // Cancelar viaje
        v1.eliminarViaje(viaje2);

        System.out.println("Después de cancelar un viaje:");

        for (Viaje v : v1.getViajes()) {
            System.out.println("Destino: " + v.getCiudadDestino());
        }
    }
}