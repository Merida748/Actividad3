import java.util.ArrayList;

public class Consulta {

    private String fecha;
    private ArrayList<String> sintomas;
    private ArrayList<String> diagnosticos;
    private Receta receta;

    public Consulta(String fecha, Receta receta) {
        this.fecha = fecha;
        this.receta = receta;
        sintomas = new ArrayList<>();
        diagnosticos = new ArrayList<>();
    }

    public void agregarSintoma(String s) {
        sintomas.add(s);
    }

    public void agregarDiagnostico(String d) {
        diagnosticos.add(d);
    }

    // GETTERS
    public String getFecha() {
        return fecha;
    }

    public ArrayList<String> getSintomas() {
        return sintomas;
    }

    public ArrayList<String> getDiagnosticos() {
        return diagnosticos;
    }

    public Receta getReceta() {
        return receta;
    }
}