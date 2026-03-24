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

        System.out.println("Paciente: " + p1.getNombre());
        System.out.println("Edad: " + p1.calcularEdad());

        for (Consulta c : p1.getConsultas()) {
            System.out.println("Fecha consulta: " + c.getFecha());

            for (String s : c.getSintomas()) {
                System.out.println("Sintoma: " + s);
            }

            for (String d : c.getDiagnosticos()) {
                System.out.println("Diagnostico: " + d);
            }

            for (String m : c.getReceta().getMedicamentos()) {
                System.out.println("Medicamento: " + m);
            }

            for (String r : c.getReceta().getRecomendaciones()) {
                System.out.println("Recomendacion: " + r);
            }

            System.out.println("----------------------");
        }
    }
}