import java.util.Scanner;

public class CalculadoraRepeticao {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcao;
        double a, b, resultado;
        do {
            System.out.println("\n=== CALCULADORA ===");
            System.out.println("1 - Somar");
            System.out.println("2 - Subtrair");
            System.out.println("3 - Multiplicar");
            System.out.println("4 - Dividir");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = teclado.nextInt();
            if (opcao >= 1 && opcao <= 4) {
                System.out.print("Primeiro numero: ");
                a = teclado.nextDouble();
                System.out.print("Segundo numero: ");
                b = teclado.nextDouble();
                switch (opcao) {
                    case 1: resultado = a + b; break;
                    case 2: resultado = a - b; break;
                    case 3: resultado = a * b; break;
                    case 4: 
                        if (b != 0) resultado = a / b;
                        else { System.out.println("Erro: divisao por zero!"); continue; }
                        break;
                    default: continue;
                }
                System.out.printf("Resultado: %.2f%n", resultado);
            } else if (opcao != 0) {
                System.out.println("Opcao invalida!");
            }
        } while (opcao != 0);
        System.out.println("Programa encerrado.");
        teclado.close();
    }
}