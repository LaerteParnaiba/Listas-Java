package Q3;

public class Smartphone implements AparelhoTelefonico, NavegadorInternet, ReprodutorMusical {


    @Override
    public void ligar(){
        System.out.println("Fazendo uma liagação...");
    }

    @Override
    public  void atender(){
        System.out.println("Atendendo a chamada...");
    }

    @Override
    public void exibirPagina(){
        System.out.println("Exibindo Página Web...");
    }

    @Override
    public void adicionarNovaAba(){
        System.out.println("Nova aba adicionada no navegador.");
    }

    @Override
    public void tocar(){
        System.out.println("Tocando música...");
    }

    @Override
    public void pausar(){
        System.out.println("Música Pausada.");
    }



}
