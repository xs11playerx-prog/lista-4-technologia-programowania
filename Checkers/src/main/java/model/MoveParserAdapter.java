package model;

public class MoveParserAdapter implements MoveAdapter {
    @Override
    public Move adapt(String rawMove) {
        return MoveParser.parse(rawMove);
    }

    @Override
    public String formatMove(Move move) {
        if (move == null) {
            throw new IllegalArgumentException("Brak ruchu");
        }
        return MoveParser.format(move.getFromRow(), move.getFromCol())
                + "-"
                + MoveParser.format(move.getToRow(), move.getToCol());
    }
}
