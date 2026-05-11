import java.util.Scanner;

// Exercicio 1: Thiago Barbosa De Oliveira
public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        int[] numeros = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1) + " numero: ");
            numeros[i] = leitura.nextInt();
        }

        for (int i = 0; i <= numeros.length - 1; i++) {
            System.out.println("número: "+ (i+1) + " = "+numeros[i]);
        }

        leitura.close();
    }
}