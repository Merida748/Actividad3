import java.util.ArrayList;

public class Composicion {

    private String titulo;
    private int minutos;
    private int segundos;
    private String genero;
    private String fechaRegistro;
    private String fechaEstreno;

    private ArrayList<SolicitudInterpretacion> solicitudes;

    public Composicion(String titulo, int minutos, int segundos, String genero,
                       String fechaRegistro, String fechaEstreno) {

        this.titulo = titulo;
        this.minutos = minutos;
        this.segundos = segundos;
        this.genero = genero;
        this.fechaRegistro = fechaRegistro;
        this.fechaEstreno = fechaEstreno;

        solicitudes = new ArrayList<>();
    }

    public void agregarSolicitud(SolicitudInterpretacion s) {
        solicitudes.add(s);
    }

    public void mostrarSolicitudes() {
        for (SolicitudInterpretacion s : solicitudes) {
            System.out.println("Interprete: " + s.getNombreInterprete());
            System.out.println("Compania: " + s.getCompania());
            System.out.println("--------------------");
        }
    }
}