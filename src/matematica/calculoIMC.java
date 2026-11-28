package matematica;
import java.util.Scanner;

public class calculoIMC {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("========== CALCULAR O ÍNDICE DE MASSA CORPORAL (IMC)==========");

        while (true) {
            System.out.println("Digite uma opção");
            System.out.printf("1 - CALCULAR IMC%n2 - SAIR%n DIGITAR AQUI: ");
            int opcao = scanner.nextInt();

            if (opcao == 1) {
                System.out.print("Digite a sua altura em metros: ");
                double altura = scanner.nextDouble();

                System.out.print("Digite seu peso em kg: ");
                double massa = scanner.nextDouble();

                double imc = massa / (altura * altura);

                if (imc < 18) {
                    System.out.printf("IMC = %.2f%n", imc);
                    System.out.println("SITUAÇÃO: Abaixo do peso ideal!");
                } else if (imc >= 18 && imc < 25) {
                    System.out.printf("IMC = %.2f%n", imc);
                    System.out.println("SITUAÇÃO: Peso ideal!");
                } else if (imc >= 25 && imc < 30) {
                    System.out.printf("IMC = %.2f%n", imc);
                    System.out.println("SITUAÇÃO: Sobrepeso!");
                } else if (imc >= 30) {
                    System.out.printf("IMC = %.2f%n", imc);
                    System.out.println("SITUAÇÃO: Obesidade!");
                }
            } else if (opcao == 2) {
                System.out.printf("Saindo...%nPrograma encerrado!");
                scanner.close();
                break;
            } else {
                System.out.println("Opção inválida!");
            }
        }
    }
}
