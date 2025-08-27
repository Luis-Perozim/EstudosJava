public class Banco {
    public static void main(String[] args) {
        // Criando duas contas
        Conta conta1 = new Conta(1001, "João Silva");
        Conta conta2 = new Conta(1002, "Maria Santos");

        // Testando as operações bancárias

        // Depósitos
        conta1.depositar(500.0);
        conta2.depositar(300.0);

        // Consultando saldo
        System.out.println("Saldo da conta de " + conta1.getTitular() + ": R$" + conta1.consultarSaldo());
        System.out.println("Saldo da conta de " + conta2.getTitular() + ": R$" + conta2.consultarSaldo());

        // Saques válidos
        conta1.sacar(200.0);
        conta2.sacar(100.0);

        // Consultando saldo após saques
        System.out.println("Saldo da conta de " + conta1.getTitular() + " após saque: R$" + conta1.consultarSaldo());
        System.out.println("Saldo da conta de " + conta2.getTitular() + " após saque: R$" + conta2.consultarSaldo());

        // Tentando sacar um valor maior que o saldo
        conta1.sacar(400.0);  // Saldo insuficiente

        // Tentando realizar um saque com valor negativo
        conta2.sacar(-50.0);  // Valor negativo
    }
}
