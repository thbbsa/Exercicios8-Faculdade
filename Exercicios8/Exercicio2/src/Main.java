// Exercicio 2: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int[] numeros = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1)+ " numero: ");
            numeros[i] = leitura.nextInt();
        }

        for (int i = 0; i <= numeros.length - 1; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println("Numeros Pares: " + numeros[i]);
            }
        }

        System.out.println("----------------------------");

        for (int i = 0; i <= numeros.length - 1; i++) {
            if (numeros[i] % 2 != 0) {
                System.out.println("Numeros Impares: " + numeros[i]);
            }
        }

        leitura.close();
    }
}