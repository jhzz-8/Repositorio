public class Mecanicos {
    private String identificacion;
    private String nombre;
    private String telefono;
    private double precio;

    public Mecanicos(String identificacion, String nombre, String telefono, double precio) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.telefono = telefono;
        this.precio = precio;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
