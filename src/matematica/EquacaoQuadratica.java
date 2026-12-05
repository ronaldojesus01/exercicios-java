package matematica;
import java.util.Scanner;
import java.util.HashMap; import java.util.Map;

public class EquacaoQuadratica {
    // 1. Pedir os coeficientes da equação quadrática ao usuário
    public static Map<String, Object> pedirCoeficientes() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite os coeficientes abaixo");

        System.out.print("A = ");
        double coeficienteA = scan.nextDouble();

        System.out.print("B = ");
        double coeficienteB = scan.nextDouble();

        System.out.print("C = ");
        double coeficienteC = scan.nextDouble();

        Map<String, Object> coef = new HashMap<>();
        coef.put("valorCoefA", coeficienteA);
        coef.put("valorCoefB", coeficienteB);
        coef.put("valorCoefC", coeficienteC);

        return coef;
    }
    // 2. Fazer os cálculos com os coeficientes
    public static void calculos(Map<String, Object> coef) {
        double a = (double) coef.get("valorCoefA");
        double b = (double) coef.get("valorCoefB");
        double c = (double) coef.get("valorCoefC");

        if (a == 0) {
            System.out.println("A equação não é do 2º grau, pois A = 0");
        } else {
            double delta = b * b - 4 * a * c;
            if (delta < 0) {
                System.out.printf("Delta = %.2f%n", delta);
                System.out.println("A equação não possui raízes no conjunto dos números reais, pois delta é nme que zero.");
            } else if (delta == 0) {
                double raiz1E2 = -b / (2 * a);
                System.out.printf("Delta = %.2f%n", delta);
                System.out.printf("Raiz 1 e 2 = %.2f%n", raiz1E2);
            } else {
                double raiz1 = (-b + Math.sqrt(delta)) / (2 * a);
                double raiz2 = (-b - Math.sqrt(delta)) / (2 * a);

                System.out.printf("Delta = %.2f%n", delta);
                System.out.printf("Raiz 1 = %.2f%n", raiz1);
                System.out.printf("Raiz 2 = %.2f%n", raiz2);
            }
        }
    }
    // 4. Método principal
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        while (true) {
            System.out.println("Escolha um opção abaixo");
            System.out.printf("1 - Continuar%n2 - Sair%n DIGITE AQUI: ");
            int opcao = scan.nextInt();

            if (opcao == 1) {
                Map<String, Object> raizes = pedirCoeficientes();
                calculos(raizes);
            } else if (opcao == 2) {
                break;
            } else {
                System.out.println("Opção inválida!");
            }
        }


    }
}