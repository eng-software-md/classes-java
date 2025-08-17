import java.util.Scanner;

public class CalculadoraIMC {

    public static void main(String[] args) {

        Scanner leitorTeclado = new Scanner(System.in);

        // peso div (altura * altura)
        System.out.println("Digite seu peso em Kg: ");
        float peso = leitorTeclado.nextFloat();
        System.out.println("Digite sua altura em metros: ");
        float altura = leitorTeclado.nextFloat();

        float resultadoIMC = peso / (altura * altura);

        System.out.println("IMC: " + resultadoIMC);

        leitorTeclado.close();
    }

}