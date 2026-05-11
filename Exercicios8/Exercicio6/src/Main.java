// Exercicio 6: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] A = new int[4];
        int[] B = new int[7];
        int[] C = new int[11];

        Scanner leitura = new Scanner(System.in);

        System.out.println("Vetor A");

        for (int i = 0; i < 4; i++) {
            System.out.print("Digite o " + (i + 1) + " numero: ");
            A[i] = leitura.nextInt();
        }

        System.out.println("Vetor B");

        for (int i = 0; i < 7; i++) {
            System.out.print("Digite o " + (i + 1) + " numero: ");
            B[i] = leitura.nextInt();
        }

        // Vetor C

        System.out.println("\n-------------------------------------\n");

        for (int i = 0; i < 11; i++) {
            if (i <= 3) {
                C[i] = A[i];
            } else {
                C[i] = B[i - A.length];
            }
        }

        System.out.println("Vetor C\n");

        for (int i = 0; i <= C.length - 1; i++) {
            System.out.println("Vetor C: " + C[i]);
        }
        
        leitura.close();
    }
}