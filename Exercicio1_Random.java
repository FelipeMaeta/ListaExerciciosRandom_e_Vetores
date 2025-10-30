import java.util.Random;

public class Exercicio1_Random {
    public static void main(String[] args) {

        Random random = new Random();
        int tamanho = 10;
        int[] numerosSorteados = new int[tamanho];
        int menorElemento;


        System.out.println("Números sorteados (entre 1 e 10):");
        for (int i = 0; i < tamanho; i++) {
            numerosSorteados[i] = 1 + random.nextInt(10);
            System.out.println("Posição " + i + ": " + numerosSorteados[i]);
        }
        menorElemento = numerosSorteados[0];

        for (int i = 1; i < tamanho; i++) {
            if (numerosSorteados[i] < menorElemento) {
                menorElemento = numerosSorteados[i];
            }
        }
        System.out.println("\nO menor elemento no vetor é: " + menorElemento);
    }
}
