public class RepuestosUtil {
    private String repuesto;
    private int cantidad;
    private double costo;


    public RepuestosUtil(String repuesto, int cantidad, double costo) {
        this.repuesto = repuesto;
        this.cantidad = cantidad;
        this.costo = costo;
    }

    public String getRepuesto() {
        return repuesto;
    }

    public void setNombre(String nombre) {
        this.repuesto = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }
}
