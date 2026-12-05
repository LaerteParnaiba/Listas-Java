# Questão 1 -

Em Java, tudo o que pode ser lançado com `throw` ou capturado com `catch` descende da classe `Throwable`.
Ela é a raiz da hierarquia e fornece métodos como `getMessage()`, `getCause()` e `printStackTrace()`.
Dela derivam dois ramos principais, `Error` e `Exception`. Capturar `Throwable` diretamente não é recomendado,
pois isso inclui também os erros graves.

A classe `Error` representa falhas sérias, geralmente da JVM ou do ambiente,
das quais a aplicação normalmente não consegue se recuperar. Por isso, o compilador não obriga o seu tratamento e,
na maioria dos casos, não se deve capturá-la.

A classe `Exception` representa condições que a aplicação pode querer tratar.
Com exceção do ramo de `RuntimeException`, suas subclasses são verificadas (checked),
ou seja, o compilador obriga o programador a tratá-las com `try/catch` ou a declará-las com `throws`.
Elas costumam estar ligadas a recursos externos, como arquivos e bancos de dados.

A classe `RuntimeException` é uma subclasse de `Exception`, mas é não verificada (unchecked),
portanto o tratamento não é obrigatório. Em geral, ela indica um erro de programação, que deve ser corrigido no próprio código.

Ao criar uma exceção personalizada, estenda `Exception` se quem chama o método puder se recuperar da falha,
ou `RuntimeException` se o problema for um erro de programação.


# Questão 2 -

O try-with-resources, disponível desde o Java 7, é uma forma do bloco `try` que fecha automaticamente os recursos declarados entre parênteses.
O fechamento acontece ao final do bloco, mesmo que uma exceção seja lançada.

Ele deve ser usado sempre que o código abrir um recurso que precise ser fechado, como arquivos, conexões com banco de dados e sockets.
Em comparação com o fechamento manual no `finally`, deixa o código mais curto e evita o vazamento de recursos.

Um exemplo é a leitura da primeira linha de um arquivo, em que o `leitor` é fechado automaticamente:

```java
try (BufferedReader leitor = new BufferedReader(new FileReader("dados.txt"))) {
    System.out.println(leitor.readLine());
} catch (IOException e) {
    System.out.println("Erro ao ler o arquivo");
}
```

São compatíveis os recursos que implementam a interface `AutoCloseable`, que define o método `close()`.
A interface `Closeable`, voltada a operações de entrada e saída, estende `AutoCloseable` e também pode ser usada.
Classes criadas pelo programador funcionam da mesma forma, desde que implementem uma delas.

# Questão 3 -

O multi-catch, introduzido no Java 7, permite tratar vários tipos de exceção em um único bloco `catch`, separando-os com o símbolo `|`.
Ele deve ser usado quando o tratamento é o mesmo, pois evita a repetição de código.

O principal cuidado é que as exceções listadas não podem ter relação de herança entre si.
Por exemplo, usar `FileNotFoundException | IOException` causa erro de compilação, porque a primeira é subclasse da segunda.
Além disso, a variável da exceção é implicitamente `final`, portanto não pode receber outro valor dentro do bloco.
 