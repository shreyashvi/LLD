package questions.tictactoe;

import org.antlr.v4.runtime.misc.Pair;
import questions.tictactoe.model.*;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class TicTacToeGame {
    Deque<Player> players;
    Board board;
    Player winner;

    public void initializeGame() {
        Player player1 = new Player("player1", new PlayingPieceX());
        Player player2 = new Player("player2", new PlayingPieceO());
        players = new LinkedList<>();

        players.add(player1);
        players.add(player2);
        board = new Board(3);
    }

    public GameStatus startGame(){
        boolean noWinner = false;

        while(!noWinner) {
            Player currentPlayer = players.removeFirst();
            board.printBoard();

            List<Pair<Integer, Integer>> freeSpace = board.getFreeCells();
            if(freeSpace.isEmpty()){
                noWinner = false;
                continue;
            }

            System.out.println("Player "+ currentPlayer.playerName + " enter the row and col ");
            Scanner inputScanner = new Scanner(System.in);
            String s = inputScanner.nextLine();
            String[] values = s.split(",");
            int row = Integer.parseInt(values[0]);
            int col = Integer.parseInt(values[1]);

            boolean isValidMove = board.addPiece(row, col, currentPlayer.playingPiece);
            if(!isValidMove){
                System.out.println("Not a correct move, try again");
                players.addFirst(currentPlayer);
                continue;
            }
            players.addLast(currentPlayer);

            boolean isWinner = checkForWinner(row, col, currentPlayer.playingPiece.pieceType);
            if(isWinner){
                board.printBoard();
                winner = currentPlayer;
                return GameStatus.WIN;
            }
        }
        return GameStatus.DRAW;
    }

    public boolean checkForWinner(int row, int col, PieceType pieceType) {
        boolean rowMatch = true;
        boolean colMatch = true;
        boolean diagMatch = true;
        boolean antiDiagMatch = true;

        for(int i =0;i<board.size;i++){
            if(board.board[row][i] == null || board.board[row][i].pieceType != pieceType) {
                rowMatch = false;
                break;
            }
        }

        for(int i =0;i<board.size;i++){
            if(board.board[i][col] == null || board.board[i][col].pieceType != pieceType){
                colMatch = false;
                break;
            }
        }

        for(int i =0,j=0; i< board.size; i++,j++){
            if(board.board[i][j] == null || board.board[i][j].pieceType != pieceType){
                diagMatch = false;
                break;
            }
        }

        for(int i=0, j = board.size-1; i<board.size; i++, j--){
            if(board.board[i][j] == null || board.board[i][j].pieceType != pieceType){
                antiDiagMatch = false;
                break;
            }
        }
        return rowMatch || colMatch || diagMatch || antiDiagMatch;
    }
}
