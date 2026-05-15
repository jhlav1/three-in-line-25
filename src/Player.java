import java.util.Scanner;

public class Player {
    private final Scanner scanner;

    public Player() {
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println();
            System.out.println("******* Three In Line *******");
            System.out.println("The available positions in the game");

            char[][] referenceBoard = {
                    {'1', '2', '3'},
                    {'4', '5', '6'},
                    {'7', '8', '9'}
            };
            Gaming.printBoard(referenceBoard);

            System.out.println("This game is ready to start");

            char[][] board = {
                    {' ', ' ', ' '},
                    {' ', ' ', ' '},
                    {' ', ' ', ' '}
            };
            Gaming.printBoard(board);

            boolean gameOver = false;
            while (!gameOver) {
                Gaming.player1(board, scanner);
                Gaming.printBoard(board);
                if (Gaming.isGameOver(board)) {
                    gameOver = true;
                    continue;
                }

                Gaming.player2(board, scanner);
                Gaming.printBoard(board);
                if (Gaming.isGameOver(board)) {
                    gameOver = true;
                }
            }

            // Spelet är över – fråga om ny omgång - game is over
            System.out.print("Vill du spela igen? (j/n): ");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (!answer.equals("j") && !answer.equals("ja")) {
                System.out.println("Tack för spelet!");
                break;
            }
        }

    }
}