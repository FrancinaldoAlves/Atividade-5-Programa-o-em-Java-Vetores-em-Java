import java.util.Scanner;

public class MainQuestao6 {
    public static void main(String[] args) {
        int[] numeros = new int[]{4, 8, 15, 16, 23, 42};
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int numeroUsuario = input.nextInt();

        for (int i = 0; i < numeros.length; i++) {
            if (numeroUsuario == numeros[i]) {
                System.out.println("Seu numero faz parte do vetor");
                break;
            }
            else {
                System.out.println("Seu numero nao pertence ao vetor");
                break;
            }
        }
    }
}
