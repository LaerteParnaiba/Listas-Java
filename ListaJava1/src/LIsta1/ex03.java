package LIsta1;

import java.util.Scanner;
public class ex03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero inteiro\n");
        int num = scanner.nextInt();
        int count = 0;
        int count_primo = 0;
        for (int k = 2; k <= num; k++){
            for (int i = 1; i<=k; i++) {
                if (k % i == 0) {
                    count++;

                }
            }
            if(count==2){
                count_primo++;
        }
            count = 0;

    }
     System.out.printf(" o numero de primos entre 2  e " +num+ " eh :" +count_primo);
    }
}
