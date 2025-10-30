import java.util.Scanner;

public class Exercicio4_Vet {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int tamanho = 5;
        int[] vetorA = new int[tamanho];
        int[] vetorB = new int[tamanho];

        System.out.println("Preencha o Vetor A:");
        for (int i = 0; i < tamanho; i++) {
            System.out.println("Digite o " + (i + 1) + "º elemento de A:");
            vetorA[i] = entrada.nextInt();
        }

        for (int i = 0; i < tamanho; i++) {
            vetorB[i] = vetorA[i] * 3;
        }

        System.out.println("\nElementos do Vetor B (A * 3):");
        for (int i = 0; i < tamanho; i++) {
            System.out.println("B[" + i + "] = " + vetorB[i]);
        }

        entrada.close();
    }
}
