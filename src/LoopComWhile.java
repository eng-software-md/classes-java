import java.util.Scanner;

public class LoopComWhile {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o numero de vezes para ser executado o loop: ");
        int contador = teclado.nextInt();
        int valor = 1;

//        while ( valor <= contador ) {
//            System.out.println(valor);
//            valor = valor + 1;
//        }

        while ( valor <= contador ) {
            if ( valor % 2 == 0 ) {
                System.out.println(valor);
            }
            valor++;
        }

        teclado.close();
    }

}
