public class Valida_Cpf {
    public static void main(String[] args) {
        String cpf = "45291313862";

        if (validarCPF(cpf)) {
            System.out.println("CPF válido!");
        } else {
            System.out.println("CPF inválido!");
        }
    }

    public static boolean validarCPF(String cpf) {
        // Verifica se o CPF tem 11 dígitos
        if (cpf.length() != 11) {
            return false;
        }

        // Verifica se recebeu apenas numeros
        if (!cpf.matches("[0-9]+")) {
            return false;
        }

        // Calcula o primeiro dígito verificador
        int soma1 = 0;
        for (int i = 0; i < 9; i++) {
            soma1 += (cpf.charAt(i) - '0') * (10 - i);
        }
        int digito1 = (soma1 * 10) % 11;
        if (digito1 == 10 || digito1 == 11) {
            digito1 = 0;
        }

        // Calcula o segundo dígito verificador
        int soma2 = 0;
        for (int i = 0; i < 10; i++) {
            soma2 += (cpf.charAt(i) - '0') * (11 - i);
        }
        int digito2 = (soma2 * 10) % 11;
        if (digito2 == 10 || digito2 == 11) {
            digito2 = 0;
        }

        // Compara com os dígitos recebidos
        if (cpf.charAt(9) - '0' == digito1 && cpf.charAt(10) - '0' == digito2) {
            return true;
        } else {
            return false;
        }
    }
}