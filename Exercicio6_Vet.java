public class Exercicio6_Vet {
    public static void main(String[] args) {

        int[] A = {10, 28, 38, 48};

        int[] B = {8, 16, 25, 22, 50, 27, 24};

        int[] C = new int[A.length + B.length];

        for (int i = 0; i <A.length; i++) {
            C[i] = A[i];
        }
        for (int i = 0; i <B.length; i++) {
            C[A.length + i] = B[i];
        }
        System.out.println("Vetor A: ");
        for (int valor : A) {
            System.out.println(valor + " ");
        }
        System.out.println("Vetor B: ");
        for (int valor : B) {
            System.out.println(valor + " ");
        }
        System.out.println("\n\nVetor C (junção de A e B;");
        for (int valor : C) {
            System.out.println(valor + " ");

        }
    }
}
