## 1-Questão

 - Getters e Setters são  uma boa prática, pois eles escondem a parte interna do código,
 essa idéia se chama encapsulamento. A centralidade dessa idéia de encapsulamento é justamente
esconder como o objeto guarda seus dados por dentro, e expor só um jeito de acessar e alterar isso,
por meio dos getters e setters. Quando o atributo é public, qualquer parte do programapode escrever qualquer  valor nele.
Com um atributo privado e um setter, a classe decide as regras de quem pode mudar o quê, e sob quais condições.

```public class ContaBancaria {
private double saldo;

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo < 0) {
            throw new IllegalArgumentException("Saldo nao pode ser negativo");
        }
        this.saldo = saldo;
    }
}
```
## 2-Questão

- a) Quais informações você considera relevantes para representar um livro em um sistema?
     - Nome do livro, autor, ano de lançamento, quantidade de exemplares, gênero,código, disponibilidade.
- b) Por que podemos dizer que uma classe Livro seria uma abstração no seu código?
    -  A classe Livro é uma abstração porque representa apenas as características
        do livro que são relevantes para o sistema da biblioteca (título, autor,
         ano, gênero, disponibilidade), ignorando detalhes que não importam para o
         controle, como cor da capa, peso ou tipo do papel. Ela é uma representação
         simplificada do livro real.
- c) Liste ao menos 3 métodos que fariam sentido existir nessa classe.
    - emprestar() --> empresta um livro e diminui ou zera a quantidade de exemplares, se  for o ultimo livro o livro fica indisponível.
    - devolver()  --> Quando o usuário devolver o livro aumenta a quantidade exemplares, se o livro estiver indisponível fica disponível.
    - reservar()  --> Quando o livro estiver indesponível o usuário pode reservar o livro, até que ele esteja disponível.
    - alterardata_devolução --> Quando  data de devolução estiver se aproximando o usuário pode alterar a data para entregar o livro futuramente.