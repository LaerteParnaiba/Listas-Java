package LIsta1;

import java.util.Scanner;
import java.util.Locale;
public class ex01 {
    public static void main(String[] args){
          Scanner scanner = new Scanner(System.in);
        scanner.useLocale(new Locale("pt", "BR"));

          System.out.println("digite o nome do aluno ");
          String nome = scanner.nextLine();


          System.out.println("digite a primeira nota");
          double nota1 = scanner.nextDouble();
          System.out.println("digite a segunda nota");
          double nota2 = scanner.nextDouble();
          System.out.println("digite a terceira a nota");
          double nota3 = scanner.nextDouble();

          double media = (nota1 + nota2 + (nota3*2))/4;

          if(media>=7){
              System.out.println(" parabens voce foi aprovado "+nome);
              System.out.printf("%.2f%n", media);
          }
          else{
               System.out.println("voce foi reprovado "+nome);
               System.out.printf("%.2f%n", media);
          }
        scanner.close();

    }


}