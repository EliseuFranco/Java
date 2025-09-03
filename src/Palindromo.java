import java.util.Scanner;

public class Palindromo {
    public static void main(String[] args){

        System.out.println("--------------------------------------------");
        System.out.println("\t\tVerificador de palíndromo");
        System.out.println("--------------------------------------------");
        System.out.println("Insira uma palavra ou frase: ");

        Scanner input = new Scanner(System.in);
        String palavra = input.nextLine();

        String hasPalindromo = "";
        String aux = palavra.replace(" ", "").toLowerCase();

        for (int i = palavra.length() - 1 ; i >= 0; i--){
            if (palavra.charAt(i) != ' '){
                hasPalindromo += palavra.charAt(i);
            }
        }
        if(aux.equals(hasPalindromo)){
            System.out.println("Temos um palídromo");
        } else {
            System.out.println("Não temos um palíndromo");
        }
        input.close();
    }
}