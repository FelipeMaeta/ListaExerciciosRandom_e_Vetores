import java.util.Scanner;

public class Exercicio2_Vet {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] valores = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.println("Digite o " + (i + 1) + "º valor:");
            valores[i] = entrada.nextInt();
        }

        System.out.println("\nElementos Pares:");
        for (int i = 0; i < 10; i++) {
            if (valores[i] % 2 == 0) {
                System.out.println(valores[i]);
            }
        }

        System.out.println("\nElementos Ímpares:");
        for (int i = 0; i < 10; i++) {
            if (valores[i] % 2 != 0) {
                System.out.println(valores[i]);
            }
        }
        entrada.close();
    }
}