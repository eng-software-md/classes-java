import java.util.Scanner;

public class switchCase {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int opcao;
        double valorTotal = 0;

        do {
            System.out.println("Digite uma opção do menu:");
            System.out.println("1 - Sanduiche");
            System.out.println("2 - Pizza");
            System.out.println("3 - Sorvete");
            System.out.println("0 - Sair");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Sanduiche escolhido.");
                    valorTotal += 10;
                    break;
                case 2:
                    System.out.println("Pizza escolhida.");
                    valorTotal += 30;
                    break;
                case 3:
                    System.out.println("Sorvete escolhido.");
                    valorTotal += 5;
                    break;
                case 0:
                    System.out.println("Finalizando Pedido");
                    break;
                default:
                    System.out.println("Escolha uma opção valida.");
            }

        } while (opcao != 0);

        System.out.println("Valor total do seu pedido é: " + valorTotal);
        scanner.close();
    }
}

