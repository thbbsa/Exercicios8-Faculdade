// Exercicio 3: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        String[] nomes = new String[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome " + (i +1) + " da pessoa: ");
            nomes[i] = leitura.next();
        }

        for (int i = nomes.length - 1; i >= 0 ; i--) {
            System.out.println("O nome da " + (i + 1) + " pessoa é: " + nomes[i]);
        }

        System.out.println("Primeiro nome é: " + nomes[0]);
        System.out.println("Ultimo nome é: " + nomes[nomes.length - 1]);

        leitura.close();
    }
}