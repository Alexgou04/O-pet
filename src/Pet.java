public class Pet {

    public String nome;
    public int idade;
    public String especie;
    public String raca;
    public double peso;

    public void apresentar() {
        System.out.println("Olá, meu nome é " + nome + ", tenho " + idade + " anos, sou um(a) " + especie + " da raça " + raca + " e peso " + peso + " kg.");
    }

    public void aniversario() {
        idade++;
        System.out.println("Parabéns! " + nome + " agora tem " + idade + " anos.");
    }

    public void avaliarPeso() {
        if (peso < 5) {
            System.out.println(nome + " está abaixo do peso ideal.");
        } else if (peso >= 5 && peso <= 30) {
            System.out.println(nome + " está com o peso ideal.");
        } else {
            System.out.println(nome + " está acima do peso ideal.");
        }
    }
}


