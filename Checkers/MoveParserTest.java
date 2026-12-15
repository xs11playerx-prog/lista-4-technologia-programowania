package test;

import model.Move;
import model.MoveParser;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

public class MoveParserTest {
    @Test
    void parsesValidMove() {
        Move m = MoveParser.parse("A3-B4");
        assertEquals(5, m.getFromRow()); // 3 -> row 5
        assertEquals(0, m.getFromCol());
        assertEquals(4, m.getToRow());   // 4 -> row 4
        assertEquals(1, m.getToCol());
    }

    @Test
    void rejectsInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> MoveParser.parse("Z9-Z1"));
        assertThrows(IllegalArgumentException.class, () -> MoveParser.parse("A3B4"));
    }
}
