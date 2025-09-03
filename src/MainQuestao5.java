public class MainQuestao5 {
    public static void main(String[] args) {
        int[] numeros = new int[]{2, 5, 8, 10, 15, 18};
        int numerosPares = 0;
        int numerosImpares = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                numerosPares +=1;
            }
            if (numeros[i] % 2 != 0) {
                numerosImpares +=1;
            }
        }
        System.out.println("Numeros pares: " + numerosPares);
        System.out.println("Numeros ímpares: " + numerosImpares);
    }
}
