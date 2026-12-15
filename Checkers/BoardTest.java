package test;

import model.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {
    @Test
    void initialSetupHas12PiecesEach() {
        Board b = new Board();
        int white = 0, black = 0;
        for (int r = 0; r < 8; r++)
            for (int c = 0; c < 8; c++) {
                Piece p = b.getField(r, c).getPiece();
                if (p != null) {
                    if (p.getColor() == Color.WHITE) white++;
                    else black++;
                }
            }
        assertEquals(12, white);
        assertEquals(12, black);
    }

    @Test
    void whiteMovesForward() {
        Board b = new Board();
        // A3 -> B4 (белая шашка)
        Move m = new Move(5, 0, 4, 1);
        assertTrue(b.tryMove(m, Color.WHITE));
        assertTrue(b.getField(4, 1).getPiece() != null);
        assertTrue(b.getField(5, 0).isEmpty());
    }

    @Test
    void cannotMoveOpponentPiece() {
        Board b = new Board();
        Move m = new Move(5, 0, 4, 1); // белая шашка, но ход чёрных
        assertFalse(b.tryMove(m, Color.BLACK));
    }

    @Test
    void cannotMoveBackward() {
        Board b = new Board();
        // белая шашка пытается идти назад: A3(5,0) -> B2(6,1)
        Move m = new Move(5, 0, 6, 1);
        assertFalse(b.tryMove(m, Color.WHITE));
    }

    @Test
    void simpleCaptureRemovesOpponent() {
        Board b = new Board();
        // Вручную расставим: белая на (5,0), чёрная на (4,1), поле (3,2) пусто
        b.getField(5, 0).setPiece(new Piece(Color.WHITE));
        b.getField(4, 1).setPiece(new Piece(Color.BLACK));
        // убедимся, что (3,2) пусто
        b.getField(3, 2).setPiece(null);

        Move m = new Move(5, 0, 3, 2); // взятие вперёд
        assertTrue(b.tryMove(m, Color.WHITE));
        assertTrue(b.getField(4, 1).isEmpty());
        assertEquals(Color.WHITE, b.getField(3, 2).getPiece().getColor());
    }

    @Test
    void captureBackwardAllowed() {
        Board b = new Board();
        b.getField(3, 2).setPiece(new Piece(Color.WHITE));
        b.getField(4, 1).setPiece(new Piece(Color.BLACK));
        b.getField(5, 0).setPiece(null);

        Move m = new Move(3, 2, 5, 0); // взятие назад
        assertTrue(b.tryMove(m, Color.WHITE));
        assertTrue(b.getField(4, 1).isEmpty());
    }

    @Test
    void cannotCaptureOwnPiece() {
        Board b = new Board();
        b.getField(5, 0).setPiece(new Piece(Color.WHITE));
        b.getField(4, 1).setPiece(new Piece(Color.WHITE));
        b.getField(3, 2).setPiece(null);
        Move m = new Move(5, 0, 3, 2);
        assertFalse(b.tryMove(m, Color.WHITE));
    }

    @Test
    void turnAlternates() {
        GameState s = new GameState();
        assertEquals(Color.WHITE, s.getCurrentPlayer());
        assertTrue(s.applyMove(new Move(5, 0, 4, 1)));
        assertEquals(Color.BLACK, s.getCurrentPlayer());
    }
}
