package matematica;
import java.util.Scanner;
import java.util.HashMap; import java.util.Map;
public class praticandoMetodos {
    // 1. Pedir dois números ao usuário
    public static Map<String, Object> pedirNumeros() {
        Scanner scan = new Scanner(System.in);

        System.out.print("Digite um número: ");
        double numero1 = scan.nextDouble();

        System.out.print("Digite outro número: ");
        double numero2 = scan.nextDouble();

        Map<String, Object> numeros = new HashMap<>();
        numeros.put("num1", numero1);
        numeros.put("num2", numero2);

        return numeros;
    }
    // 2. Somar os dois números informados pelo usuário
    public static double somar(Map<String, Object> numeros) {
        double n1 = (double) numeros.get("num1");
        double n2 = (double) numeros.get("num2");

        return n1 + n2;
    }
    // 3. Mostrar os dados no terminal
    public static void mostrarResultado(double resultado) {
        System.out.printf("A soma é %.2f%n", resultado);
    }
    // 4. Método principal
    public static void main(String[] args) {
        Map<String, Object> dados = pedirNumeros();
        double soma = somar(dados);
        mostrarResultado(soma);
    }
}