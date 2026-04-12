public class Main {
    public static void main(String[] args) {
        Animal newAnimal = new Animal();
        Felino newFelino = new Felino();
        Canino newCanino = new Canino();
        Lobo newLobo = new Lobo();
        Perro newPerro = new Perro();
        Tigre newTigre = new Tigre();
        GAto newGAto = new GAto();


        System.out.println(newAnimal.hacerRuido());
        System.out.println(newCanino.hacerRuido());
        System.out.println(newFelino.hacerRuido());
        System.out.println(newLobo.hacerRuido());
        System.out.println(newPerro.hacerRuido());
        System.out.println(newTigre.hacerRuido());
        System.out.println(newGAto.hacerRuido());

    }
}