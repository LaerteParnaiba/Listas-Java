## Questão 5

A classe Scanner permite ler dados digitados pelo usuário no console. Ela fica no pacote `java.util`, então é preciso importá-la.

`System.out.printf` funciona como o printf de outras linguagens (C, por exemplo), usa um formato com especificadores como `%d` (inteiro), `%s` (string) e `%f` (ponto flutuante). Para controlar quantas casas decimais aparecem, usamos `%.2f`, ou seja, aparecem apenas duas casas após a vírgula do número decimal.

Exemplo:

```java
import java.util.Scanner;

public class Exemplo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um valor do tipo Double");
        double num = scanner.nextDouble();

        // vamos supor que o usuário digitou o numero 3.725
        // a saída sairia apenas com duas casas e arredondaria
        // o número para 3.73.
        System.out.printf("%.2f%n", num);

        scanner.close();
    }
}
```

---

## Questão 6

O código abaixo contém erros de sintaxe e/ou lógica. Identifique os erros, explique cada um e reescreva o código corrigido:

```java
import java.util.Scanner;

public class Contador {
    public static void main(String args) {
        Scanner sc = new Scanner(System.in);
        int contador = 0;
        while (contador <= 5) {
            System.out.println("Contador: " + contador)
        }
    }
}
```

**Problemas no código:**

1. Precisa haver colchetes do array para o Java conhecer a entrada: `public static void main(String args[])`.
2. O contador começa em zero, porém nunca atualiza.
3. Vai gerar um looping infinito porque dentro do while não há a atualização da variável.
4. O programa está printando o contador a cada atualização e não ao final, o que talvez não seja o ideal. Isso depende do tipo de problema que o programa está resolvendo.
5. Está faltando um `;` depois na linha de impressão.

**Código corrigido:**

```java
import java.util.Scanner;

public class Contador {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int contador = 0;
        while (contador <= 5) {
            contador++;
        }
        System.out.println("Contador: " + contador);
    }
}
```   