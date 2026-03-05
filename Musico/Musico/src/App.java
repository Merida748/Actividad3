public class App {

    public static void main(String[] args) {

        Composicion c1 = new Composicion(
                "Noche de ronda",
                4,
                20,
                "Romantico",
                "10/02/2024",
                "15/03/2024"
        );

        SolicitudInterpretacion s1 = new SolicitudInterpretacion(
                "Carlos Rivera",
                "01/04/2024",
                "03/04/2024",
                "Sony Music"
        );

        SolicitudInterpretacion s2 = new SolicitudInterpretacion(
                "Luis Miguel",
                "05/04/2024",
                "07/04/2024",
                "Warner Music"
        );

        c1.agregarSolicitud(s1);
        c1.agregarSolicitud(s2);

        c1.mostrarSolicitudes();
    }
}