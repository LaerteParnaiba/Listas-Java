package Q5;

 import java.util.ArrayList;
 import java.util.List;

public class Main {
    public static void main(String[] args) {
        RelatorioFinanceiro relatorio = new RelatorioFinanceiro();
        Contrato contrato = new Contrato();

        List<Imprimivel> paraImprimir = new ArrayList<>();
        paraImprimir.add(relatorio);
        paraImprimir.add(contrato);

        List<EnviarPorEmail> paraEnviar = new ArrayList<>();
        paraEnviar.add(relatorio);

        for (Imprimivel doc : paraImprimir) {
            doc.imprimir();
        }

        for (EnviarPorEmail doc : paraEnviar) {
            doc.enviar("cliente@email.com");
        }
    }
}
