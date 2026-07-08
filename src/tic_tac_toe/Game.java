package tic_tac_toe;

import java.util.Scanner;

public class Game {
    private Player[] players;
    private Board board;
    private int currentPlayerIndex;
    
    public Game(Player p1, Player p2) {
        this.board = new Board(3);
        this.players = new Player[] {p1, p2};
        this.currentPlayerIndex = 0;
    }
    
    public void startGame() {
        Scanner sc = new Scanner(System.in);
        System.out.println("TIC TAC TOE Game Started!");
        System.out.println("Enter your row and col b/w 0 and 2");

        board.display();

        while(true){
            Player currentPlayer = players[currentPlayerIndex];
            System.out.println("Current Player: " + currentPlayer.getName());
            System.out.println("Symbol is: " + currentPlayer.getSymbol());
            System.out.println();

            System.out.print("Enter row: ");
            int row = sc.nextInt();
            System.out.print("Enter col: ");
            int col = sc.nextInt();

            boolean moveSuccess = board.makeMove(row, col, currentPlayer.getSymbol());
            
            if(!moveSuccess){
                System.out.println("Invalid move. Try again.");
                continue;
            }
            board.display();

            if(isWinner(currentPlayer.getSymbol())){
                System.out.println("Player " + currentPlayer.getName() + " wins!");
                break;
            }

            if(board.isBoardFull()){
                System.out.println("Game is Draw!");
                break;
            }
            switchPlayer();            
        }
        sc.close();        
    }

    private boolean isWinner(Symbol symbol) {
        return checkRows(symbol)|| checkColumns(symbol) || checkDiagonals(symbol);
    }

    private boolean checkRows(Symbol symbol){
        int size = board.getSize();
        for (int row=0; row<size; row++){
            boolean rowWin = true;
            for (int col=0; col<size; col++){
                if(board.getCell(row,col) != symbol){
                    rowWin = false;
                    break;
                }
            }
            if (rowWin){
                return true;
            }
        }
        return false;
    }

    private boolean checkColumns(Symbol symbol){
        int size = board.getSize();
        for (int col=0; col<size ; col++){
            boolean colWin = true;
            for (int row=0 ; row<size; row++){
                if(board.getCell(row,col) != symbol){
                    colWin = false;
                    break;
                }
            }
            if (colWin){
                return true;
            }
        }
        return false;
    }

    private boolean checkDiagonals(Symbol symbol){
        int size = board.getSize();

        boolean mainDiagonalWin = true;
        boolean antiDiagonalWin = true;
        
        for (int i = 0; i < size; i++) {
            if (board.getCell(i, i) != symbol) {
                mainDiagonalWin = false;
            }
            if (board.getCell(i, size - 1 - i) != symbol) {
                antiDiagonalWin = false;
            }
        }
        
        return mainDiagonalWin || antiDiagonalWin;
    }

    private void switchPlayer() {
        currentPlayerIndex = 1 - currentPlayerIndex;
    }
    
}
