import java.util.Scanner;

public class Exercicio1_Vet {
    public static void main(String[] args) {

        int[] numeros = new int[10];
        Scanner entrada = new Scanner(System.in);

        for (int i = 0; i < 10; i++) {
            System.out.println("Digite o numero " + (i + 1));
            numeros[i] = entrada.nextInt();
        }

        System.out.println("\nNúmeros lidos:");
        for (int i = 0; i < 10; i++) {
            System.out.println("numero: " + (i + 1) + " = " + numeros[i]);
        }
        entrada.close();
    }
}