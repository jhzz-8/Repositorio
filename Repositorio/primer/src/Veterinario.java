public class Veterinario {

    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private int id;
    private String nombrePropietario;
    private long numeroPropietario;

    @Override
    public String toString() {
        return "Nombre: " + nombre +
                "\nEspecie: " + especie +
                "\nRaza: " + raza +
                "\nEdad: " + edad +
                "\nID: " + id +
                "\nPropietario: " + nombrePropietario +
                "\nContacto: " + numeroPropietario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombrePropietario() {
        return nombrePropietario;
    }

    public void setNombrePropietario(String nombrePropietario) {
        this.nombrePropietario = nombrePropietario;
    }

    public long getNumeroPropietario() {
        return numeroPropietario;
    }

    public void setNumeroPropietario(long numeroPropietario) {
        this.numeroPropietario = numeroPropietario;
    }
}