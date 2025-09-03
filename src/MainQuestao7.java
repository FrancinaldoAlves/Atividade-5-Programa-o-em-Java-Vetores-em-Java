import java.util.Scanner;

public class MainQuestao7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] notas = new int[5];
        for (int i =0; i < notas.length; i++) {
            System.out.println("Digite sua nota " + (i + 1) + ": ");
            notas[i] = input.nextInt();
        }

        int soma = 0;
        for (int i =0; i < notas.length; i++) {
            soma += notas[i];
        }

        if (soma/5 >= 7) {
            System.out.println("Você passou com nota igual a 7 ou superior");
        }
        else {
            System.out.println("Você nao passou, obteve uma nota menor que 7");
        }
    }
}
