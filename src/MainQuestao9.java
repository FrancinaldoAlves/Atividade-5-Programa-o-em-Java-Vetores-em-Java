import java.util.Scanner;

public class MainQuestao9 {
    public static void main(String[] args) {
        int[] numeros = new int[]{2,5,8,10,12};
        Scanner numeroUsuario = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int input = numeroUsuario.nextInt();

        for (int i=0; i < numeros.length; i++) {
            int resultado = input * numeros[i];
            System.out.println("Resultado da multiplicação: " + resultado);
        }
    }
}
