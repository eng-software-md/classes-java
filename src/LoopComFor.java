import java.util.Scanner;

public class LoopComFor {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o número de repetições para o processamento: ");
        int repeticoes = scanner.nextInt();

        for (int i = 1; i <= repeticoes; i++) {
            System.out.println("Contador: " + i);
        }
        scanner.close();
    }
}
