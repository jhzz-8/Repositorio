public class Salon {
    //Relacion Asociacion
    private Curso[] listaCursos;
    
    //Relacion Contament
    private Pared[] listaParedes;

    public Pared[] getListaParedes() {
        return listaParedes;
    }

    public void setListaParedes(Pared[] listaParedes) {
        this.listaParedes = listaParedes;
    }

    //Relacion Sharing
    private Pared[] listaParedesPrestadas;

    public Pared[] getListaParedesPrestadas() {
        return listaParedesPrestadas;
    }

    public void setListaParedesPrestadas(Pared[] listaParedesPrestadas) {
        this.listaParedesPrestadas = listaParedesPrestadas;
    }
}
