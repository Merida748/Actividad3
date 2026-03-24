public class App {

    public static void main(String[] args) {

        Composicion c1 = new Composicion(
                "Luz de Luna",
                4,
                20,
                "Romantico",
                "2024-02-10",
                "2024-03-15"
        );

        SolicitudInterpretacion s1 = new SolicitudInterpretacion(
                "Carlos Rivera",
                "2024-04-01",
                "2024-04-03",
                "Sony Music"
        );

        SolicitudInterpretacion s2 = new SolicitudInterpretacion(
                "Luis Miguel",
                "2024-04-05",
                "2024-04-07",
                "Warner Music"
        );

        c1.agregarSolicitud(s1);
        c1.agregarSolicitud(s2);

        System.out.println("Composición: " + c1.getTitulo());
        System.out.println("Género: " + c1.getGenero());

        for (SolicitudInterpretacion s : c1.getSolicitudes()) {
            System.out.println("Interprete: " + s.getNombreInterprete());
            System.out.println("Fecha solicitud: " + s.getFechaSolicitud());
            System.out.println("Compañia: " + s.getCompania());
            System.out.println("----------------------");
        }
    }
}