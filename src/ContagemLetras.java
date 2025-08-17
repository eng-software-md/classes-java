import java.util.Scanner;

public class ContagemLetras {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma frase: ");
        String frase = scanner.nextLine();
        int quantidadeLetras = 0;

        for (int i = 0; i < frase.length(); i++) {

            char letra = frase.charAt(i);
            boolean isLetra = Character.isLetter(letra);
            if (isLetra) {
                quantidadeLetras++;
            }

//            if (frase.charAt(i) != ' ') {
//                quantidadeLetras++;
//            }
        }

        System.out.println("A quntidade de letras é: " + quantidadeLetras);

        scanner.close();

    }
}
