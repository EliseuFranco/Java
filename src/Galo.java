import java.util.Scanner;


public class Galo {

    public static void menu(){
        System.out.println("Welcome to the Tic-toc-toe game");
        System.out.println("[1] - Play against human");
        System.out.println("[2] - Plays against Machine");
        System.out.println("[0] - Sair");
    }

    public static void showTable(char[][] table){

        for (int row = 0; row < table.length; row++){

            if(row >= 1 && row <= 2){
                System.out.println("-----------");
            }
            for(int col = 0; col < table.length; col++){
                System.out.print(table[row][col] + " ");
                if (col <= 1){
                    System.out.print("| ");
                }
            }
            System.out.println();
        }

    }

    public static void fillTable(char[][] table){

        for (int row = 0; row < table.length; row++){
            for(int col = 0; col < table.length; col++){
                table[row][col] = ' ';
            }
        }
    }

    public static boolean checkEmpty(char[][] table, int row, int col){
        return table[row][col] == ' ';
    }

    public static  boolean checkOutOfRange(int row, int col){
        return row > 3 || row < 1 || col > 3 || col < 1;
    }

    public static int castDataEntry(String value, String orientation, Scanner input){

        while (true) {
            try {
                return Integer.parseInt(value);
            } catch (Exception e){
                System.out.println("Jogada inválida!");
                System.out.println("Em que " + orientation + " vai jogar[1 a 3]");
                value = input.nextLine();

            }

        }
    }

    public static boolean checkWinnerByRow(char[][] table, char symbol){

        for (int row = 0; row < table.length; row++){
           boolean allMatch = true;

            for (int col = 0; col < table[row].length; col++){
                if (table[row][col] != symbol){
                    allMatch = false;
                    break;
                }
            }
            if (allMatch) return  true;
        }
        return false;
    }

    public static boolean checkWinnerByColumn(char[][] table, char symbol){

        for (int col = 0; col < table.length; col++){
            boolean allMatch = true;

            for (int row = 0; row < table.length; row++){
                if (table[row][col] != symbol){
                    allMatch = false;
                    break;
                }
            }
            if (allMatch) return  true;
        }
        return false;
    }

    public static boolean checkDraw(char [][] table){
        int cont = 0;

        for (int row = 0; row < table.length; row++){
            for (int col = 0; col < table.length; col++){
                if (table[row][col] != ' '){
                    cont++;
                }
            }
        }
        return cont == 9;
    }

    public static boolean checkWinner(char[][] table, char symbol){
        return checkWinnerByRow(table, symbol)
                || checkWinnerByColumn(table, symbol)
                ||  table[0][0] == table[1][1] && table[1][1] == table[2][2] && table[0][0] != ' '
                ||  table[0][2] == table[1][1] && table[1][1] == table[2][0] && table[0][2] != ' ';
    }

    public static int askForMove(String orientation, Scanner input) {
        System.out.println("Em que " + orientation + " vai jogar [1 a 3]: ");
        return castDataEntry(input.nextLine(), orientation, input);
    }

    public static int getOption(Scanner input){
        while (true){

            try {
                System.out.println("Escolha uma opção: ");
                String option = input.nextLine();
                return Integer.parseInt(option);

            } catch (Exception e) {
                System.out.println("Opção inválida, escolha uma opção válida");
            }
        }
    }

    public static int generateRandomNum(){
        return (int)Math.floor(Math.random() * 3);

    }

    public static void game(char[][] table, Scanner input, char who){

        fillTable(table);

        boolean playing = true;
        char symbol = 'X';
        int row, col;

        while (playing){

            showTable(table);

            if (who == 'm' && symbol == 'O'){

                do {
                    row = generateRandomNum();
                    col = generateRandomNum();

                } while(table[row][col] != ' ');

                table[row][col] = symbol;

            } else {
                System.out.println("Jogador:" +  symbol);
                row = askForMove("linha", input);
                col = askForMove("coluna", input);

                if (checkOutOfRange(row, col)){
                    System.out.println("Jogada inválida, tente uma jogada válida [1 a 3]");
                    continue;
                }

                if (!checkEmpty(table,row-1, col -1)){
                    System.out.println("Jogada inválida, espaço preenchido");
                    continue;
                }
                table[row-1][col-1] = symbol;
            }

            if (checkWinner(table, symbol)){
                System.out.println("O jogador " + symbol + " Ganhou");
                showTable(table);
                playing = false;
            }
            if (checkDraw(table)){
                System.out.println("Houve um empate");
                playing = false;
            }
            symbol = (symbol == 'X') ? 'O' : 'X';

        }
    }

    public static void main(String[] args) {

        char[][] table = new char[3][3];
        Scanner input = new Scanner(System.in);
        String answer;
        int option;

        System.out.println("---------------------------------");
        menu();
        System.out.println("---------------------------------");
        option = getOption(input);

        while (option != 1 && option != 2 && option != 0){
            System.out.println("Não existe essa opção escolha [1, 2 ou 0]: ");
            option = getOption(input);
        }

        if (option == 1){
            do {
                System.out.println("Human vs Human");
                game(table, input, 'h');
                System.out.println("Deseja jogar novamente? [s/n]: ");
                answer = input.nextLine();

                while(!answer.equals("n") && !answer.equals("s")){
                    System.out.println("Resposta inválida, responsda [s/n]: ");
                    answer = input.nextLine();
                }

                if(answer.equals("s")){
                    fillTable(table);
                }

            } while (!answer.equals("n"));
        }
        else if (option == 2){
            System.out.println("Human vs Machine");
            game(table, input, 'm');
            System.out.println("Deseja jogar novamente? [s/n]: ");
            answer = input.nextLine();

        }

        input.close();
        System.out.println("<< GAME OVER >>");

    }
}