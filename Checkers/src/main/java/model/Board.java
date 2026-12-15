package model;

public class Board {
    private final Field[][] fields = new Field[8][8];

    public Board() {
        for (int r = 0; r < 8; r++)
            for (int c = 0; c < 8; c++)
                fields[r][c] = new Field(r, c);
        setupInitial();
    }

    private void setupInitial() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 8; c++)
                if (fields[r][c].isDark())
                    fields[r][c].setPiece(new Piece(Color.BLACK));

        for (int r = 5; r < 8; r++)
            for (int c = 0; c < 8; c++)
                if (fields[r][c].isDark())
                    fields[r][c].setPiece(new Piece(Color.WHITE));
    }

    public Field getField(int r, int c) { return fields[r][c]; }
    public boolean inBounds(int r, int c) { return r >= 0 && r < 8 && c >= 0 && c < 8; }

    
    public boolean tryMove(Move m, Color player) {
        if (!inBounds(m.getFromRow(), m.getFromCol()) || !inBounds(m.getToRow(), m.getToCol()))
            return false;
        Field from = fields[m.getFromRow()][m.getFromCol()];
        Field to   = fields[m.getToRow()][m.getToCol()];
        if (from.isEmpty() || to.isEmpty() == false) return false;
        if (from.getPiece().getColor() != player) return false;
        if (!to.isDark()) return false;

        int dr = m.getToRow() - m.getFromRow();
        int dc = m.getToCol() - m.getFromCol();

        int forward = (player == Color.WHITE) ? -1 : 1;

        
        if (dr == forward && Math.abs(dc) == 1) {
            to.setPiece(from.getPiece());
            from.setPiece(null);
            return true;
        }

        
        if (Math.abs(dr) == 2 && Math.abs(dc) == 2) {
            int midR = m.getFromRow() + dr / 2;
            int midC = m.getFromCol() + dc / 2;
            Field mid = fields[midR][midC];
            if (mid.isEmpty()) return false;
            if (mid.getPiece().getColor() == player) return false;
            
            mid.setPiece(null);
            to.setPiece(from.getPiece());
            from.setPiece(null);
            return true;
        }

        return false;
    }

    
    public String render() {
        StringBuilder sb = new StringBuilder();
        sb.append("   A B C D E F G H\n");
        for (int r = 0; r < 8; r++) {
            sb.append(8 - r).append("  ");
            for (int c = 0; c < 8; c++) {
                if (!fields[r][c].isDark()) {
                    sb.append(". ");
                } else if (fields[r][c].isEmpty()) {
                    sb.append("_ ");
                } else {
                    sb.append(fields[r][c].getPiece().toString()).append(" ");
                }
            }
            sb.append(" ").append(8 - r).append("\n");
        }
        sb.append("   A B C D E F G H\n");
        return sb.toString();
    }
}
