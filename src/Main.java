public class Main {
    public static void main(String[] args) {
        Animal animal1 = new Animal("urso");
        Cachorro animal2 = new Cachorro();
        Gato animal3 = new Gato();
        Vaca animal4 = new Vaca();

        fazerAnimalEmitirSom(animal1);
        fazerAnimalEmitirSom(animal2);
        fazerAnimalEmitirSom(animal3);
        fazerAnimalEmitirSom(animal4);
    }

    public static void fazerAnimalEmitirSom(Animal animal) {
        animal.emitirSom();
    }
}