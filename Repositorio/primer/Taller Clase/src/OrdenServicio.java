import java.time.LocalDate;

public class OrdenServicio {
    private String codigo;
    private String descripcion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double costo;

    public OrdenServicio(String codigo, String descripcion, LocalDate fechaInicio, LocalDate fechaFin, double costo) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.costo = costo;
    }

    public String getCodigo(){
        return codigo;
    }
    public  void setCodigo(String codigo){
        this.codigo = codigo;
    }

    public String getDescripcion(){
        return descripcion;
    }
    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public LocalDate getFechaInicio(){
        return fechaInicio;
    }
    public void setFechaInicio(LocalDate fechaInicio){
        this.fechaInicio = fechaInicio;
    }

    public LocalDate geyFechaFin(){
        return fechaFin;
    }
    public void setFechaFin(LocalDate fechaFin){
        this.fechaFin = fechaFin;
    }

    public double getCosto(){
        return costo;
    }
    public void setCosto(double costo){
        this.costo = costo;
    }
}