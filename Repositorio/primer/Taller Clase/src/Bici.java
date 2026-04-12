public class Bici {
    private String nombre;
    private String serial;
    private String color;

    public Bici(String nombre, String serial, String color) {
        this.nombre = nombre;
        this.serial = serial;
        this.color = color;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
