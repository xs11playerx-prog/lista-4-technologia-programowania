package model;

public interface MoveAdapter {
    Move adapt(String rawMove);
    String formatMove(Move move);
}
