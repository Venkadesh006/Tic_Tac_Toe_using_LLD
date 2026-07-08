package tic_tac_toe;

public class Main {
    public static void main(String[] args) {
        System.out.println("TIC TAC TOE GAME");
        Player p1 = new Player("Player1", Symbol.X);
        Player p2 = new Player("Player2", Symbol.O);

        Game game = new Game(p1, p2);
        game.startGame();
        
    }
}
