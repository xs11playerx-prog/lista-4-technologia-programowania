package model;

public class Field {
    private final int row; // 0..7
    private final int col; // 0..7
    private Piece piece;

    public Field(int row, int col) { this.row = row; this.col = col; }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public Piece getPiece() { return piece; }
    public void setPiece(Piece piece) { this.piece = piece; }
    public boolean isEmpty() { return piece == null; }

    public boolean isDark() { return (row + col) % 2 == 1; }
}
