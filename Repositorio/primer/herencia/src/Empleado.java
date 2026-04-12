import java.util.ArrayList;

public class Empleado extends Persona {
    private String sueldo;
    private String cargo;
    private ArrayList<Empleado> listaEmpleados;


    public Empleado(String nombre, String cedula, String sueldo, String cargo) {
        super(nombre,cedula);
        this.sueldo = sueldo;
        this.cargo = cargo;
        listaEmpleados = new ArrayList<>();
    }



    public String getSueldo() {
        return sueldo;
    }

    public void setSueldo(String sueldo) {
        this.sueldo = sueldo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return "Empleado{" + "sueldo=" + sueldo + ", cargo=" + cargo + '}';
    }
}
