public class Calculadora {
    public static void main(String[] args) {
        int numero1 = 15;
        int numero2 = 3;

        // Realiza operações
        int soma = numero1 + numero2;
        int subtracao = numero1 - numero2;
        int multiplicacao = numero1 * numero2;

        // Verifica a divisão por zeroD
        double divisao = 0;
        if (numero2 != 0) {
            divisao = (double) numero1 / numero2;
        } else {
            System.out.println("Erro: Divisão por zero não permitida.");
        }

        //Resultados
        System.out.println("Resultados:");
        System.out.println("Soma: " + numero1 + " + " + numero2 + " = " + soma);
        System.out.println("Subtração: " + numero1 + " - " + numero2 + " = " + subtracao);
        System.out.println("Multiplicação: " + numero1 + " * " + numero2 + " = " + multiplicacao);

        // Exibindo a divisão caso for valida
        if (numero2 != 0) {
            System.out.println("Divisão: " + numero1 + " / " + numero2 + " = " + divisao);
        }
    }
}