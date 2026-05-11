// Exercicio 5: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] A = new int[5];
        int[] B = new int[5];
        int[] C = new int[5];

        Scanner leitura = new Scanner(System.in);

        System.out.println("Vetor A");

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o " + (i + 1) + " numero: ");
            A[i] = leitura.nextInt();
        }

        System.out.println("Vetor B");

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o " + (i + 1) + " numero: ");
            B[i] = leitura.nextInt();
        }

        for (int i = 0; i < 5; i++) {
           C[i] = A[i] - B[i];
        }

        System.out.println("Vetor C");

        for (int i = 0; i <= C.length - 1; i++) {
            System.out.println("Vetor C: " + C[i]);
        }

        leitura.close();
    }
}