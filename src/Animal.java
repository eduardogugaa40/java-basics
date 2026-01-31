public class Animal {

    String nome;

    Animal(){

    }

    Animal(String nome){
        this.nome = nome;
    }

    public void emitirSom() {
        System.out.printf("O %s fez um som!\n", this.nome);
    }
}
