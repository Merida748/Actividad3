public class SolicitudInterpretacion {

    private String nombreInterprete;
    private String fechaSolicitud;
    private String fechaAutorizacion;
    private String compania;

    public SolicitudInterpretacion(String nombreInterprete, String fechaSolicitud,
                                   String fechaAutorizacion, String compania) {
        this.nombreInterprete = nombreInterprete;
        this.fechaSolicitud = fechaSolicitud;
        this.fechaAutorizacion = fechaAutorizacion;
        this.compania = compania;
    }

   
    public String getNombreInterprete() {
        return nombreInterprete;
    }

    public String getFechaSolicitud() {
        return fechaSolicitud;
    }

    public String getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public String getCompania() {
        return compania;
    }

  
    public void setCompania(String compania) {
        this.compania = compania;
    }
}