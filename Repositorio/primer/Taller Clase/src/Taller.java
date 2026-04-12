import java.time.LocalDate;

public class Taller{
    private String nit;
    private String nombre;
    private String direccion;

    public Taller(String nit, String nombre, String direccion) {
        this.nit = nit;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean registrarCliente(String cedula, String nombre, String telefono, String direccion, LocalDate fechaNacimiento) {

        return false;
    }

    public boolean eliminarPropietario(String cedulaElim) {
        return false;
    }
}