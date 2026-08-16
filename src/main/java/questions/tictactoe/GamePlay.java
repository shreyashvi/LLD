package questions.tictactoe;

import questions.tictactoe.model.GameStatus;

public class GamePlay {
   public static void main(String[] args) {
       TicTacToeGame game = new TicTacToeGame();
       game.initializeGame();
       GameStatus status = game.startGame();
       switch (status) {
           case WIN:
               System.out.println(game.winner.playerName + " win");
               break;
           case DRAW:
               System.out.println("Game draw");
               break;
           default:
               System.out.println("Game end");
               break;

       }
   }
}
