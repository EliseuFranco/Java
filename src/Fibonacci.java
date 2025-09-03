import java.util.Scanner;

public class Fibonacci{
    public static void main(String[] args) {

        int n1 = 0 , n2 = 1 , n3 = 0;

        // Os dois primeiros termos da sequência são definidos como 0 e 1 ou seja casos neutros ou base
        // Os próximos termons da sequência são obtidos através da soma entre o atual e o anterior
        // Ou seja o terceiro termo seria 1 + 0 = 1 sequerncia 0 1 1
        // O quarto seria 1 + 1 = 2 sequência 0 1 1 2 etc

        Scanner input = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int numero = input.nextInt();

        if (numero <= 0) {
            System.out.println("Número de termos inválidos" );
        }
        else if (numero == 1) {
            System.out.println("F(" + n2 + ") = " + n2);
        }
        else {
            System.out.print("F(" + numero + ") = " +  " " + n2 );
            for (int i = 2; i <= numero; i++) {
                n3 = n2 + n1;
                n1 = n2;
                n2 = n3;

                System.out.print(" " + n3);
            }
        }
        input.close();
    }

}