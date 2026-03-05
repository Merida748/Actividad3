import java.util.ArrayList;

public class Vehiculo {

    private String marca;
    private String modelo;
    private double cargaMaxima;
    private String fechaAdquisicion;

    private ArrayList<Viaje> viajes;

    public Vehiculo(String marca, String modelo, double cargaMaxima, String fechaAdquisicion) {

        this.marca = marca;
        this.modelo = modelo;
        this.cargaMaxima = cargaMaxima;
        this.fechaAdquisicion = fechaAdquisicion;

        viajes = new ArrayList<>();
    }

    public void agregarViaje(Viaje v) {
        viajes.add(v);
    }

    public void eliminarViaje(Viaje v) {
        viajes.remove(v);
    }

    public void mostrarViajes() {

        for (Viaje v : viajes) {
            System.out.println("Destino: " + v.getCiudadDestino());
            System.out.println("Monto: " + v.getMontoViaje());
            System.out.println("-------------------");
        }
    }
}