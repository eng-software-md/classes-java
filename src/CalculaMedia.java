import java.util.Scanner;

public class CalculaMedia {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Digite a primeira nota: ");
        float nota1 = teclado.nextFloat();
        System.out.println("Digite a segunda nota: ");
        float nota2 = teclado.nextFloat();
        System.out.println("Digite a terceira nota: ");
        float nota3 = teclado.nextFloat();

        double media = (nota1 + nota2 + nota3) / 3;

        System.out.println("A média do aluno é: " + media);

        if (media >= 6) {
            System.out.println("O aluno foi aprovado.");
        } else {
            System.out.println("O aluno foi reprovado.");
        }

        teclado.close();

    }
}
