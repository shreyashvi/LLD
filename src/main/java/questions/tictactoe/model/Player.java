package questions.tictactoe.model;

public class Player {
    public String getPlayerName() {
        return playerName;
    }

    public PlayingPiece getPlayingPiece() {
        return playingPiece;
    }

    public final String playerName;
    public final PlayingPiece playingPiece;

    public Player(final String playerName, final PlayingPiece playingPiece) {
        this.playerName = playerName;
        this.playingPiece = playingPiece;
    }

}
