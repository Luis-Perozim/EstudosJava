import java.util.Arrays;

public class AnalisadorArray {
    public static void main(String[] args) {
        int[] numeros = {23, 45, 12, 67, 89, 34, 56, 78, 90, 12};

        System.out.println("Array original:");
        exibirArray(numeros);

        // Análises
        calcularMedia(numeros);
        encontrarMaiorMenor(numeros);
        contarParesImpares(numeros);

        System.out.println("\nArray ordenado:");
        ordenarArray(numeros);
        exibirArray(numeros);
    }

    // Método para exibir o array
    public static void exibirArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Método para ordenar o array
    public static void ordenarArray(int[] arr) {
        Arrays.sort(arr);  // Ordena o array em ordem crescente
    }

    // Método para calcular a média
    public static void calcularMedia(int[] arr) {
        double soma = 0;
        for (int num : arr) {
            soma += num;
        }
        double media = soma / arr.length;
        System.out.println("Média dos valores: " + media);
    }

    // Método para encontrar o maior e o menor valor
    public static void encontrarMaiorMenor(int[] arr) {
        int maior = arr[0];
        int menor = arr[0];

        for (int num : arr) {
            if (num > maior) {
                maior = num;
            }
            if (num < menor) {
                menor = num;
            }
        }

        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);
    }

    // Método para contar números pares e ímpares
    public static void contarParesImpares(int[] arr) {
        int pares = 0;
        int impares = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("Quantidade de números pares: " + pares);
        System.out.println("Quantidade de números ímpares: " + impares);
    }
}
