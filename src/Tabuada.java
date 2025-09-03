import java.util.Scanner;



public class Tabuada {
    public static void main (String[] args){

        Scanner input = new Scanner(System.in);
        String res = "s";

        while(!res.equals("n")) {
            System.out.println("Digite um número para ver a atabuada: ");
            int numero = input.nextInt();

            for (int i = 1; i <= 10; i++){
                System.out.println(numero + " x " + i + " = " + (numero * i));
            }
            System.out.println("Quer ver outra tabuada? (s/n)");
            res = input.next();

            if(res.toLowerCase().equals("n")){
                break;
            }
            while(!res.equalsIgnoreCase("s") && !res.equalsIgnoreCase("n")){
                System.out.println("Resposta inválida!, escolha uma resposta válida");
                System.out.println("Quer ver outra tabuada? (s/n)");
                res = input.next();
            }
        }
        System.out.println("<< PROGRAMA ENCERRADO >>");
        input.close();

    }
}