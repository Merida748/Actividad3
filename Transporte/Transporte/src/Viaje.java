public class Viaje {

    private String ciudadDestino;
    private String direccion;
    private String fechaViaje;
    private String fechaRegreso;
    private String descripcionCarga;
    private double montoViaje;

    public Viaje(String ciudadDestino, String direccion, String fechaViaje,
                 String fechaRegreso, String descripcionCarga, double montoViaje) {

        this.ciudadDestino = ciudadDestino;
        this.direccion = direccion;
        this.fechaViaje = fechaViaje;
        this.fechaRegreso = fechaRegreso;
        this.descripcionCarga = descripcionCarga;
        this.montoViaje = montoViaje;
    }

    public String getCiudadDestino() {
        return ciudadDestino;
    }

    public double getMontoViaje() {
        return montoViaje;
    }
}