import java.util.Scanner;

public class MainQuestao2 {
    public static void main(String[] args) {
        int[] numeros = new int[]{5, 15, 25, 35, 45};
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um indíce de 0 a 4: ");
        int indice = input.nextInt();
        numeros[0] = 5;
        numeros[1] = 15;
        numeros[2] = 25;
        numeros[3] = 35;
        numeros[4] = 45;

        switch (indice) {
            case 0 -> System.out.println("Seu número correspondente: " + (numeros[0]));
            case 1 -> System.out.println("Seu número correspondente: " + (numeros[1]));
            case 2 -> System.out.println("Seu número correspondente: " + (numeros[2]));
            case 3 -> System.out.println("Seu número correspondente: " + (numeros[3]));
            case 4 -> System.out.println("Seu número correspondente: " + (numeros[4]));
            default -> System.out.println("Opção inválida");
        }
    }
}
