import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Quantas notas deseja adicionar? ");
        int quantidade = input.nextInt();
        double[] notas = new double[quantidade];
        double media = 0;
        double soma = 0;
        double maior = 0;
        double menor = 0;

        for(int i = 0; i <quantidade; i++){
            System.out.println("Digite a nota " + (i + 1) + ":");
            double nota = input.nextDouble();
            notas[i] = nota;
            soma += nota;
            if (i == 0){
                maior = nota;
                menor = nota;
            }
            else {
                if(nota > maior){
                    maior = nota;
                }
                if(nota < menor){
                    menor = nota;
                }
            }
        }
        System.out.print("Notas inseridas: ");
        for(int i = 0; i < quantidade; i++){
            System.out.print(notas[i] + " ");
        }
        System.out.println();
        media = soma/quantidade;
        System.out.println("Média: " + media);
        System.out.println("Maior nota: " + maior);
        System.out.println("Menor nota: " + menor);
        input.close();
    }
}