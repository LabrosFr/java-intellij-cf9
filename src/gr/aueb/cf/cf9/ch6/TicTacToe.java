package gr.aueb.cf.cf9.ch6;

import java.util.Scanner;

/**
 * A game on tic-tac-toe that the user can play on the console
 * against the computer.
 */
public class TicTacToe {
    public static void main(String[] args) {

        Scanner userInput = new Scanner(System.in);
        final int gridSize = 3;// For a 3x3 grid.
        char[][] grid = new char[gridSize][gridSize];
        boolean firstPlayer = false; //If true user is the first player.
        boolean firstPlayersTurn = true; //If false second player plays.
        int[] userCoordinates = new int[2];
        boolean gameWon = false;

        System.out.println("Would you like to play a game of tic-tac-toe?");
        if (userInput.next().equalsIgnoreCase("YES")) {
            initGrid(grid, gridSize);
        } else {
            System.out.println("Thank you for participating!");
            System.exit(0);
        }
        System.out.println("\nWould you like to play first?");
        firstPlayer = userInput.next().equalsIgnoreCase("YES");
        do {
            if ((firstPlayer && firstPlayersTurn) || (!firstPlayer && !firstPlayersTurn)) {
                int[] currentCoords;
                do {
                    currentCoords = getCoordinates();
                    int row = currentCoords[0];
                    int col = currentCoords[1];
                    if (isMarked(grid, row, col)) {
                        System.out.println("The cell is marked please select another cell.");
                    } else {
                        break;
                    }
                } while (true);
                userMarkGrid(grid, currentCoords, firstPlayersTurn, firstPlayer);
                drawGrid(grid,gridSize);
                if(winningCondition(grid)){
                    System.out.println("*****YOU WIN THE GAME!!!CONGRATS!!!*****");
                    gameWon = true;
                }

            } else {
                cpuMarkGrid(grid, firstPlayersTurn);
                System.out.println("\nThe computer played.");
                drawGrid(grid,gridSize);
                if(winningCondition(grid)){
                    System.out.println("*****THE COMPUTER WINS...GAME OVER*****");
                    gameWon = true;
                }
            }
            firstPlayersTurn = !firstPlayersTurn;

        } while (!gameWon);
    }

    //Functions
    public static void initGrid(char[][] grid, final int gridSize) {
        for (int i = 0; i <= grid.length - 1; i++) {
            for (int j = 0; j <= grid.length - 1; j++) {
                grid[i][j] = ' ';
                switch (j) {
                    case 0 -> System.out.printf("%c|", grid[i][j]);
                    case 1 -> System.out.printf("%c", grid[i][j]);
                    case 2 -> System.out.printf("|%c", grid[i][j]);
                }
            }
            if (i <= grid.length - (gridSize - 1)) {
                System.out.println("\n-----");
            }
        }
    }

    public static char userMarkGrid(char[][] grid, int[] coordinates, boolean firstPlayersTurn, boolean firstPlayer) {//Marks the grid to the specified coordinate with "O" or "X" respectively.
        int x = coordinates[0];
        int y = coordinates[1];

        if (firstPlayersTurn) {//Assigns the appropriate symbol to the grid.
            grid[x][y] = 'X';
        } else {
            grid[x][y] = 'O';
        }
        return grid[x][y];
    }

    public static char cpuMarkGrid(char[][] grid, boolean firstPlayersTurn) {
        int x;
        int y;
        do {
            x = (int) (Math.random() * 3);
            y = (int) (Math.random() * 3);
            if (isMarked(grid, x, y)) {
                System.out.println("\nThe cpu chose an already marked cell!");
            } else {
                break;
            }
        } while (true);
        if (firstPlayersTurn) {//Assigns the appropriate symbol to the grid.
            grid[x][y] = 'X';
        } else {
            grid[x][y] = 'O';
        }
        return grid[x][y];
    }

    public static int[] getCoordinates() {
        Scanner userInput = new Scanner(System.in);
        int[] userCoordinates = new int[2];
        System.out.println("\nIt's your turn! Please input a cell coordinate in the format of X,Y.");
        String[] splitCoordinates = userInput.next().split(",");
        int coordinateX = Integer.parseInt(splitCoordinates[0]);
        int coordinateY = Integer.parseInt(splitCoordinates[1]);
        return userCoordinates = new int[]{coordinateX, coordinateY};
    }

    public static boolean isMarked(char[][] grid, int x, int y) {//Checks if a cell is marked.
        return grid[x][y] != ' ';
    }

    public static boolean winningCondition(char[][] grid) {
        for (int i = 0; i <= grid.length - 1; i++) {

            if (grid[i][0] != ' ' && grid[i][0] == grid[i][1] && grid[i][0] == grid[i][2]) {//Check horizontal match in all lines
                System.out.printf("\n%c wins horizontally!!!",grid[i][0]);
                return true;
            }
            if (grid[0][i] != ' ' && grid[0][i] == grid[1][i] && grid[0][i] == grid[2][i]) {
                System.out.printf("\n%c wins vertically!!!",grid[0][i]);
                return true;
            }
            if (grid[0][0] != ' ' && grid[0][0] == grid[1][1] && grid[0][0] == grid[2][2]) {
                System.out.printf("\n%c wins diagonally!!!",grid[0][i]);
                return true;
            }
            if (grid[0][2] != ' ' && grid[0][2] == grid[1][1] && grid[0][2] == grid[2][0]) {
                return true;
            }
        }
        return false;
    }

    public static boolean boardIsFull(char[][] grid){
        for (int i = 0; i <= grid.length - 1; i++){
            for (int j = 0; j <= grid.length - 1; j++) {
                if (grid[i][j] == ' '){
                    return false;
                }
            }
        }
        return false;
    }
    public static void drawGrid(char[][] grid, final int gridSize) {
        for (int i = 0; i <= grid.length - 1; i++) {
            for (int j = 0; j <= grid.length - 1; j++) {
                switch (j) {
                    case 0 -> System.out.printf("%c|", grid[i][j]);
                    case 1 -> System.out.printf("%c", grid[i][j]);
                    case 2 -> System.out.printf("|%c", grid[i][j]);
                }
            }
            if (i <= grid.length - (gridSize - 1)) {
                System.out.println("\n-----");
            }
        }
    }
}