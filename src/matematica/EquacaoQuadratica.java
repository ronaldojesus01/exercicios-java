package matematica;
import java.util.Scanner;

public class EquacaoQuadratica {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("========== FÓRMULA RESOLUTIVA DE EQUAÇÃO QUADRÁTICA ==========");
        System.out.println("AX² + Bx + C = 0");

        while (true) {
            System.out.println("Digite uma opção");
            System.out.printf("1 - DIGITAR COEFICIENTES%n2 - SAIR%nDIGITAR AQUI: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.println("Digite os coeficientes A, B e C abaixo. Estrutura básica ax² + bx + c = 0");

                System.out.print("A = ");
                double a = scanner.nextDouble();

                if (a == 0) {
                    System.out.println("A equação não é do 2º grau, pois A = 0");
                } else {
                    System.out.print("B = ");
                    double b = scanner.nextDouble();

                    System.out.print("C = ");
                    double c = scanner.nextDouble();

                    double delta = b * b - 4 * a * c;

                    if (delta < 0) {
                        System.out.printf("Delta = %.2f%n", delta);
                        System.out.println("A equação não possui raízes reais, pois delta é menor que zero!");
                    } else if (delta == 0) {
                        double raiz1e2 = - b / (2 * a);
                        System.out.printf("Delta = %.2f%n", delta);
                        System.out.printf("Raiz 1 e 2 = %.2f%n", raiz1e2);
                    } else {
                        double raiz1 = (- b + Math.sqrt(delta)) / (2 * a);
                        double raiz2 = (- b - Math.sqrt(delta)) / (2 * a);
                        System.out.printf("Delta = %.2f%n", delta);
                        System.out.printf("Raiz 1 = %.2f%n", raiz1);
                        System.out.printf("Raiz 2 = %.2f%n", raiz2);
                    }
                }
            }
            else {
                System.out.printf("Saindo...%nPrograma encerrado!");
                scanner.close();
                break;
            }
        }

    }
}
