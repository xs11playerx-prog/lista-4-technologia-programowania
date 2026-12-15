package model;

public class GameState {

        private final Board board;
        private Color currentPlayer;

        public GameState() {
            this.board = new Board();
            this.currentPlayer = Color.WHITE; 
        }

        public Board getBoard() { return board; }
        public Color getCurrentPlayer() { return currentPlayer; }

        public boolean applyMove(Move m) {
            boolean ok = board.tryMove(m, currentPlayer);
            if (ok) currentPlayer = currentPlayer.opposite();
            return ok;
        }
    }

