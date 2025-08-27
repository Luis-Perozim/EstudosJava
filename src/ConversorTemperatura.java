public class ConversorTemperatura {

    // Método para converter Celsius para Fahrenheit
    public static double celsiusParaFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    // Método para converter Fahrenheit para Celsius
    public static double fahrenheitParaCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    // Método para converter Celsius para Kelvin
    public static double celsiusParaKelvin(double celsius) {
        return celsius + 273.15;
    }

    // Método para exibir uma tabela de conversões de 0°C a 100°C
    public static void exibirTabela() {
        System.out.println("Tabela de Conversões de Temperatura (0°C a 100°C):");
        System.out.println("Celsius\tFahrenheit\tKelvin");
        for (int celsius = 0; celsius <= 100; celsius++) {
            double fahrenheit = celsiusParaFahrenheit(celsius);
            double kelvin = celsiusParaKelvin(celsius);
            System.out.printf("%d\t%.2f\t\t%.2f\n", celsius, fahrenheit, kelvin);
        }
    }

    public static void main(String[] args) {
        // Teste dos métodos
        double celsius = 25.0;
        double fahrenheit = 77.0;

        System.out.println("Convertendo " + celsius + "°C para Fahrenheit: " + celsiusParaFahrenheit(celsius));
        System.out.println("Convertendo " + fahrenheit + "°F para Celsius: " + fahrenheitParaCelsius(fahrenheit));
        System.out.println("Convertendo " + celsius + "°C para Kelvin: " + celsiusParaKelvin(celsius));

        // Exibindo a tabela de conversões
        exibirTabela();
    }
}
