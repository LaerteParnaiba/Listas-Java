package Q5;

public class Pessoa {
    private final int idade;

    public Pessoa(int idade) throws IdadeInvalidaException {
        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException("Idade inválida: " + idade);
        }
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }

    public static void main(String[] args) {
        int[] testes = {25, -3, 200};

        for (int valor : testes) {
            try {
                Pessoa pessoa = new Pessoa(valor);
                System.out.println("Idade aceita: " + pessoa.getIdade());
            } catch (IdadeInvalidaException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}