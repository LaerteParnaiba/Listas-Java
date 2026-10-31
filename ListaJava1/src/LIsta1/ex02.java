package LIsta1;

import java.util.Scanner;

public class ex02 {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um numero inteiro");
        int num = scanner.nextInt();



        if(num%3==0 && num%5==0){
            System.out.println("eh multiplo de ambos");
            return;
        }
        if(num%3==0){
            System.out.println("eh multiplo de 3");
            return;
        }
        if(num%5==0){
            System.out.println("eh multiplo de 5");
             return;
        }

            System.out.println("nao eh multiplo de nenhum");



    }
}
