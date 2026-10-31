package Q5;

public class RelatorioFinanceiro implements Imprimivel, EnviarPorEmail  {


    @Override
    public void imprimir(){
        System.out.println("Imprimindo reltório financeiro...");
    }


    @Override
    public void enviar(String email){
        System.out.println("Enviando Relatório Financeiro..." + email);
    }

}
