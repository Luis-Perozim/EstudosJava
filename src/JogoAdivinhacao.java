import java.util.Scanner;
import java.util.Random;

public class JogoAdivinhacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100) + 1;
        int tentativas = 0;
        int palpite = 0;

        System.out.println("Bem-vindo ao Jogo da Adivinhação!");
        System.out.println("Tente adivinhar um número entre 1 e 100.");

        // Loop principal do jogo
        while (palpite != numeroSecreto) {
            System.out.print("Digite seu palpite: ");

            // Verificando se a entrada é válida
            if (scanner.hasNextInt()) {
                palpite = scanner.nextInt();

                // Verificando se o palpite está dentro do intervalo
                if (palpite < 1 || palpite > 100) {
                    System.out.println("Por favor, insira um número entre 1 e 100.");
                    continue;
                }

                // Incrementando o contador de tentativas
                tentativas++;

                // Dicas para o jogador
                if (palpite < numeroSecreto) {
                    System.out.println("Tente um número maior.");
                } else if (palpite > numeroSecreto) {
                    System.out.println("Tente um número menor.");
                } else {
                    System.out.println("Parabéns! Você acertou o número em " + tentativas + " tentativas.");
                }
            } else {
                // Caso o jogador insira um valor inválido
                System.out.println("Entrada inválida! Por favor, insira um número.");
                scanner.next(); // Limpar o buffer do scanner
            }
        }

        scanner.close();
    }
}
