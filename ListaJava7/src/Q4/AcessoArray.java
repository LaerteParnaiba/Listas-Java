package Q4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AcessoArray {
    public static void main(String[] args) {
        int[] numeros = new int[5];

        try (Scanner entrada = new Scanner(System.in)) {
            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Digite o " + (i + 1) + "º número: ");
                numeros[i] = entrada.nextInt();
            }

            System.out.print("Qual índice deseja acessar (0 a 4)? ");
            int indice = entrada.nextInt();

            System.out.println("Valor no índice " + indice + ": " + numeros[indice]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Índice inválido! Use um valor de 0 a 4.");
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida! Digite apenas números inteiros.");
        }
    }
}
