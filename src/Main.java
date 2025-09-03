import java.util.Scanner;


/*
public class Main  {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Informe uma número para ver a sua tabuada: ");
        int numero = scanner.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
    }
}


public class Main  {
    public static void main(String[] args) {
        int valor = 5;
        int fatorial = valor;
        for (int i = valor-1; i >= 1; i--) {
            fatorial *= i;
        }
        System.out.println("Fatorial de : "+ valor + " é " + fatorial);
    }
}
*/

public class Main{
    public  static void main(String[] args){

        Scanner input = new Scanner(System.in);
        int numero;
        int maior = 0;
        int menor = 0;

        System.out.println("Digite um numero: ");
        numero = input.nextInt();

        if(numero == 0){
            System.out.println("Programa encerrado");
        }
        else {
            maior = numero;
            menor = numero;

            while (true){
                System.out.println("Digite um numero: ");
                numero = input.nextInt();

                if (numero == 0){
                    break;
                } else  {
                    if (numero > maior){
                        maior = numero;
                    }
                    if (numero < menor){
                        menor = numero;
                    }

                }
            }
            System.out.println("O maior número digitado foi: " + maior);
            System.out.println("O menor número digitado foi: " + menor);
        }

        input.close();
    }
}