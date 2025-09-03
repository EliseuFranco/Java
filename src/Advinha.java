import java.util.Scanner;

public class Advinha {
    public static void main (String[] args){

        System.out.println("----------------------------------------");
        System.out.println("\t\t\tJogo da advinha");
        System.out.println("----------------------------------------");

        Scanner input = new Scanner(System.in);
        int random = (int)(Math.random() * 100) + 1;

        while(true){
            System.out.println("Tente advinihar o número [1 à 100]: ");
            int numero = input.nextInt();

            if(numero == random){
                System.out.println("🎉🎉 você acertou, eu pensei no número: " + random);
                break;

            } else if(numero < random ){
                if ((random - numero) <= 5){
                    System.out.println("QUENTE, ");
                } else if ((random - numero) <= 10){
                    System.out.print(("MORNO, "));
                }
                else {
                    System.out.print("FRIO, ");
                }
                System.out.print("O número SECRETO é maior");

            } else if(numero > random){
                if ((numero - random) <= 5){
                    System.out.println("QUENTE🔥");
                } else if((numero - random) <= 10){
                    System.out.println("MORNO, ");
                } else {
                    System.out.print("FRIO🧊, ");
                }
                System.out.print("O número secreto é menor");
            }
            System.out.println();

        }
        input.close();

    }
}