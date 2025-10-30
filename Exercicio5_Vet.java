import java.util.Scanner;

public class Exercicio5_Vet {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int tamanho = 5;
        int[] vetorA = new int[tamanho];
        int[] vetorB = new int[tamanho];
        int[] vetorC = new int[tamanho];

        System.out.println("Preencha o Vetor A:");
        for (int i = 0; i < tamanho; i++) {
            System.out.println("Digite o " + (i + 1) + "º elemento de A:");
            vetorA[i] = entrada.nextInt();
        }

        System.out.println("\nPreencha o Vetor B:");
        for (int i = 0; i < tamanho; i++) {
            System.out.println("Digite o " + (i + 1) + "º elemento de B:");
            vetorB[i] = entrada.nextInt();
        }

        for (int i = 0; i < tamanho; i++) {
            vetorC[i] = vetorA[i] - vetorB[i];
        }

        System.out.println("\nElementos do Vetor C (A - B):");
        for (int i = 0; i < tamanho; i++) {
            System.out.println("C[" + i + "] = " + vetorC[i]);
        }
        entrada.close();
    }
}
