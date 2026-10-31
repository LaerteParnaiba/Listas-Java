package LIsta1;

import java.util.Scanner;

public class ex04 {
    public static  void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int[] vet= new int[5];
       System.out.println("digite 5 numeros entre 1 & 30");
        for(int i = 0 ; i< 5 ; i++){
              vet[i] =  scanner.nextInt();

        }

        for(int k = 0 ; k<5 ; k++){
              int i = vet[k];
             while (i!=0){
                 System.out.print("*");

                 i--;
             }
             System.out.println();
        }
    }
}
