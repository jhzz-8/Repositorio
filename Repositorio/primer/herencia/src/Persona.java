public abstract class Persona {
    protected  String nombre;
    protected String Cedula;

     public Persona(String nombre, String cedula){
         this.nombre = nombre;
         this.Cedula = cedula;
     }



    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return Cedula;
    }

    public void setCedula(String cedula) {
        Cedula = cedula;
    }
}
