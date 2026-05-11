// Exercicio 4: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int[] A = new int[5];
        int[] B = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o " + (i + 1) + " numero: ");
            A[i] = leitura.nextInt();
        }

        for (int i = 0; i < 5; i++) {
           B[i] = A[i] * 3;
        }

        for (int i = 0; i <= A.length - 1; i++) {
            System.out.println("Vetor A: " + A[i]);
        }

        System.out.println("--------------------------------");

        for (int i = 0; i <= B.length - 1; i++) {
            System.out.println("Vetor B: " + B[i]);
        }
    }
}