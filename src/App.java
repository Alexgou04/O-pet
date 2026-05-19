public class App {
    public static void main(String[] args) throws Exception {
        Pet pet1 = new Pet();
        pet1.nome = "Rex";
        pet1.idade = 5;
        pet1.especie = "Cachorro";
        pet1.peso = 20.5;

        Pet pet2 = new Pet();
        pet2.nome = "Miau";
        pet2.idade = 3;
        pet2.especie = "Gato";
        pet2.peso = 4.2;
        
        System.out.println("Pet 1: " + pet1.nome + ", " + pet1.idade + " anos, " + pet1.especie);
        System.out.println("Pet 2: " + pet2.nome + ", " + pet2.idade + " anos, " + pet2.especie);

        pet1.apresentar();
        pet2.apresentar();
        pet1.aniversario();  
        pet1.avaliarPeso();
        pet2.aniversario();
        pet2.avaliarPeso();
        
    }
}
