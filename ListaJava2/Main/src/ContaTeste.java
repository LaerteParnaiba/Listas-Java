import java.util.Scanner;

public class ContaTeste {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o numero da conta");
        int numero = sc.nextInt();
        sc.nextLine();

        System.out.print("Digite o nome do titular");
        String titular = sc.nextLine();

        ContaCorrente conta = new ContaCorrente(numero,titular,0f);
     int opcao;
       do {
           System.out.println("\n--- MENU ---");
           System.out.println("1 - Depositar");
           System.out.println("2 - Sacar");
           System.out.println("3 - Consultar saldo");
           System.out.println("0 - Sair");
           System.out.print("Escolha uma opção: ");
           opcao = sc.nextInt();

           switch (opcao) {
               case 1:
                   System.out.print("Digite o valor do depósito");
                   float Deposito = sc.nextFloat();
                   conta.depositar(Deposito);
                   break;
               case 2:
                   System.out.print("Digite o valor que deseja sacar");
                   float Valor = sc.nextFloat();
                   conta.sacar(Valor);
                   break;
               case 3:
                   System.out.printf("Seu saldo: %.2f%n", conta.consultar_saldo() );
                   break;
               case 0:
                   System.out.println("Saindo!");
                   break;
               default:
                   System.out.println("Opcão inválida");


           }


       }while(opcao!=0);


    }

}
