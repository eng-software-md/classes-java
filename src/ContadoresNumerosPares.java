import java.util.Scanner;

public class ContadoresNumerosPares {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserir o valor para contagem de pares: ");
        int valor = scanner.nextInt();
        int contLoop = 0;

        for (int contador = 0; contador <= valor; contador += 2) {
            if ( contador % 2 == 0) {
                System.out.println(contador);
                contLoop = contLoop + 1;
            }
        }

        System.out.println("Existem: " + contLoop + " numeros pares");

        scanner.close();

    }
}
