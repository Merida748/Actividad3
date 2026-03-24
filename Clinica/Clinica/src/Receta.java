import java.util.ArrayList;

public class Receta {

    private ArrayList<String> medicamentos;
    private ArrayList<String> recomendaciones;

    public Receta() {
        medicamentos = new ArrayList<>();
        recomendaciones = new ArrayList<>();
    }

    public void agregarMedicamento(String m) {
        medicamentos.add(m);
    }

    public void agregarRecomendacion(String r) {
        recomendaciones.add(r);
    }

    // GETTERS
    public ArrayList<String> getMedicamentos() {
        return medicamentos;
    }

    public ArrayList<String> getRecomendaciones() {
        return recomendaciones;
    }
}