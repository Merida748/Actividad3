public class App {

    public static void main(String[] args) {

        Paciente p1 = new Paciente(
                "Juan Perez",
                "JUAP900101",
                "1990-01-01"
        );

        Receta r1 = new Receta();
        r1.agregarMedicamento("Paracetamol");
        r1.agregarRecomendacion("Reposo 3 dias");

        Consulta c1 = new Consulta("2025-03-01", r1);

        c1.agregarSintoma("Fiebre");
        c1.agregarSintoma("Dolor de cabeza");

        c1.agregarDiagnostico("Gripe");

        p1.agregarConsulta(c1);

        System.out.println("Edad del paciente: " + p1.calcularEdad());
    }
}