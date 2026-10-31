package Q4;

public class Main {
    static void main() {
        OperacaoMatematica soma = ((a,b) -> a + b) ;
        OperacaoMatematica subtracao = ((a,b) -> a - b) ;
        OperacaoMatematica mult =  ((a, b) -> a * b) ;
        OperacaoMatematica divisao = ((a, b) -> a/b) ;

        System.out.println("Soma :" +soma.executar(10,5));
        System.out.println("Subtração :" +subtracao.executar(10,5));
        System.out.println("Multiplicação :" +mult.executar(10,5));
        System.out.println("Divisão :" +divisao.executar(10,5));

    }
}
