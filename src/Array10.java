import java.util.Scanner;
import java.util.ArrayList;

public class Array10

        {
            public static boolean isPalindromial(String word){

                StringBuilder inverted = new StringBuilder();

                for(int i= word.length() - 1;i >= 0; i--){
                    char ch = word.charAt(i);
                    if (ch != ' '){
                        inverted.append(Character.toLowerCase(ch));
                    }
                }
                word = word.toLowerCase().replaceAll("[^a-z0-9]","");
                System.out.println(word);
                return inverted.toString().equals(word);
            }

            // TODO PROGRAMA É EXUTADO AQUI DENTRO
            public static void main(String[] args) {

                System.out.println(isPalindromial("A torre da derrota")); // true
                System.out.println(isPalindromial("ovo")); // true
                System.out.println(isPalindromial("Hoje")); // false
                System.out.println(isPalindromial("momo")); // false

            }
        }