## Questão 1

**A partir de qual versão do Java foi possível implementar métodos com corpo (default ou static) nas interfaces?**

A partir do **Java 8** (lançado em 2014). Antes disso, interfaces só podiam ter métodos abstratos (sem corpo) e constantes.

**Qual é a utilidade de métodos `default` e `static` dentro de interfaces?**

### Métodos `default`

- Permitem fornecer uma implementação padrão dentro da própria interface, que as classes que a implementam herdam automaticamente.
- Possibilitam **evoluir uma interface sem quebrar a compatibilidade**: ao adicionar um novo método, as classes já existentes não precisam ser alteradas,
- pois recebem a implementação padrão.
- Foi assim que o Java 8 adicionou métodos como `forEach` em `Iterable` e `stream` em `Collection`, sem quebrar código antigo.
- Reduzem código repetido, pois a lógica comum fica na interface.
- As classes podem sobrescrever (`@Override`) o método caso precisem de um comportamento diferente.

### Métodos `static`

- Pertencem à interface e não às classes que a implementam, sendo chamados diretamente por `NomeDaInterface.metodo()`.
- Servem como **métodos utilitários** ou de apoio (por exemplo, métodos auxiliares ou fábricas) relacionados à interface,
- sem a necessidade de criar uma classe separada, como `Collections` ou `Utils`.
- Não são herdados pelas classes implementadoras nem podem ser sobrescritos.

### Exemplo

```java
public interface Veiculo {
    void acelerar(); // método abstrato

    default void buzinar() { // método default
        System.out.println("Beep beep!");
    }

    static Veiculo criarPadrao() { // método static
        return () -> System.out.println("Acelerando...");
    }
}
```

---

## Questão 2

**Explique como as interfaces ajudam na construção de sistemas desacoplados e de fácil manutenção.
Dê um exemplo prático de um cenário no desenvolvimento de software onde o uso de interfaces é preferível ao uso direto de classes concretas.**

### Como as interfaces ajudam

Uma interface define **o que** deve ser feito (o contrato), sem dizer **como** será feito.
Assim, quem a utiliza depende apenas do contrato e não de uma implementação específica. Isso traz:

- **Baixo acoplamento:** trocar uma implementação não exige alterar o código que a utiliza.
- **Facilidade de manutenção e extensão:** novas funcionalidades são adicionadas criando novas classes que implementam a interface,
- sem mexer no código existente.
- **Facilidade de testes:** é possível usar uma implementação falsa nos testes, sem depender de serviços externos.

### Exemplo prático: envio de notificações

Um sistema precisa notificar o cliente, hoje por e-mail, mas no futuro talvez por SMS.
Usando uma interface, a classe que envia a notificação não precisa saber qual meio está sendo usado:

```java
public interface Notificador {
    void enviar(String mensagem);
}

public class EmailNotificador implements Notificador {
    public void enviar(String mensagem) {
        System.out.println("E-mail: " + mensagem);
    }
}

public class SmsNotificador implements Notificador {
    public void enviar(String mensagem) {
        System.out.println("SMS: " + mensagem);
    }
}

public class Pedido {
    private Notificador notificador;

    public Pedido(Notificador notificador) {
        this.notificador = notificador;
    }

    public void confirmar() {
        notificador.enviar("Pedido confirmado!");
    }
}
```

Para trocar o meio de notificação, basta passar outra implementação, sem alterar a classe `Pedido`:

```java
new Pedido(new EmailNotificador()).confirmar();
new Pedido(new SmsNotificador()).confirmar();
```

Se `Pedido` usasse diretamente a classe `EmailNotificador`,
qualquer mudança no meio de envio exigiria alterar a própria classe `Pedido`.