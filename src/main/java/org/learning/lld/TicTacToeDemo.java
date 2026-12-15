package org.learning.lld;
import java.util.Scanner;

public class TicTacToeDemo {

    public static void main(String[] args) {
        Player player1 = new Player("Akshat", Symbol.X);
        Player player2 = new Player("Rahul", Symbol.O);
        TicTacToeGame game = new TicTacToeGame(player1, player2);
        game.start();
    }
}

enum Symbol {
    X, O, EMPTY
}

enum GameStatus {
    IN_PROGRESS,
    WON,
    DRAW
}

class Player {

    private final String name;
    private final Symbol symbol;

    public Player(String name, Symbol symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public Symbol getSymbol() {
        return symbol;
    }
}

class Board {
    private static final int SIZE = 3;
    private final Symbol[][] grid;

    public Board() {
        grid = new Symbol[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                grid[row][col] = Symbol.EMPTY;
            }
        }
    }

    public boolean isValidMove(int row, int col) {
        return row >= 0 && row < SIZE &&
                col >= 0 && col < SIZE &&
                grid[row][col] == Symbol.EMPTY;
    }

    public void makeMove(int row, int col, Symbol symbol) {
        if (!isValidMove(row, col)) {
            throw new IllegalArgumentException("Invalid move");
        }
        grid[row][col] = symbol;
    }

    public boolean hasWon(Symbol symbol) {
        for (int row = 0; row < SIZE; row++) {
            if (grid[row][0] == symbol &&
                    grid[row][1] == symbol &&
                    grid[row][2] == symbol) {
                return true;
            }
        }

        for (int col = 0; col < SIZE; col++) {
            if (grid[0][col] == symbol && grid[1][col] == symbol && grid[2][col] == symbol) {
                return true;
            }
        }

        if (grid[0][0] == symbol && grid[1][1] == symbol && grid[2][2] == symbol) {
            return true;
        }

        // Check anti-diagonal
        if (grid[0][2] == symbol && grid[1][1] == symbol && grid[2][0] == symbol) {
            return true;
        }
        return false;
    }

    public boolean isFull() {

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {

                if (grid[row][col] == Symbol.EMPTY) {
                    return false;
                }
            }
        }

        return true;
    }

    public void display() {
        System.out.println("\n-------------");
        for (int row = 0; row < SIZE; row++) {
            System.out.print("| ");
            for (int col = 0; col < SIZE; col++) {
                Symbol symbol = grid[row][col];
                String value = symbol == Symbol.EMPTY ? " " : symbol.toString();
                System.out.print(value + " | ");
            }
            System.out.println("\n-------------");
        }
    }
}

// ==================== GAME ====================

class TicTacToeGame {

    private final Board board;
    private final Player[] players;
    private int currentPlayerIndex;
    private GameStatus status;

    public TicTacToeGame(Player player1, Player player2) {

        if (player1 == null || player2 == null ||
                player1.getSymbol() == player2.getSymbol() ||
                player1.getSymbol() == Symbol.EMPTY ||
                player2.getSymbol() == Symbol.EMPTY) {
            throw new IllegalArgumentException("Invalid players");
        }

        this.board = new Board();
        this.players = new Player[]{player1, player2};
        this.currentPlayerIndex = 0;
        this.status = GameStatus.IN_PROGRESS;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        while (status == GameStatus.IN_PROGRESS) {
            board.display();
            Player currentPlayer = players[currentPlayerIndex];
            System.out.println(currentPlayer.getName() + " (" + currentPlayer.getSymbol() + "), enter row and column (0-2):");
            int row = scanner.nextInt();
            int col = scanner.nextInt();
            if (!board.isValidMove(row, col)) {
                System.out.println("Invalid move! Try again.");
                continue;
            }
            board.makeMove(row, col, currentPlayer.getSymbol());
            if (board.hasWon(currentPlayer.getSymbol())) {
                status = GameStatus.WON;
                board.display();
                System.out.println(currentPlayer.getName() + " wins!");
            } else if (board.isFull()) {
                status = GameStatus.DRAW;
                board.display();
                System.out.println("Game is a draw!");
            } else {
                currentPlayerIndex = (currentPlayerIndex + 1) % 2;
            }
        }
    }
}
