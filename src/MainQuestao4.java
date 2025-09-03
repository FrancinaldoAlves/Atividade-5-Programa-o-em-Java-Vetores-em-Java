import java.util.Scanner;

public class MainQuestao4 {
    public static void main(String[] args) {
        int[] numeros = new int[6];
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Escreva o " + (i + 1) + "º numero: ");
            numeros[i] = input.nextInt();
        }

        int maior = numeros[0];
        int menor = numeros[0];

        for (int i=0; i < numeros.length; i++) {
            if (numeros[i] > maior ) {
                maior = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }
        System.out.println("Seu maior numero: " + maior);
        System.out.println("Seu menor numero: " + menor);
    }
}
