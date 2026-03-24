import java.util.ArrayList;
import java.time.LocalDate;
import java.time.Period;

public class Paciente {

    private String nombre;
    private String rfc;
    private String fechaNacimiento;

    private ArrayList<Consulta> consultas;

    public Paciente(String nombre, String rfc, String fechaNacimiento) {
        this.nombre = nombre;
        this.rfc = rfc;
        this.fechaNacimiento = fechaNacimiento;
        consultas = new ArrayList<>();
    }

    public void agregarConsulta(Consulta c) {
        consultas.add(c);
    }

    public int calcularEdad() {
        LocalDate nacimiento = LocalDate.parse(fechaNacimiento);
        return Period.between(nacimiento, LocalDate.now()).getYears();
    }

    // GETTERS
    public String getNombre() {
        return nombre;
    }

    public ArrayList<Consulta> getConsultas() {
        return consultas;
    }
}