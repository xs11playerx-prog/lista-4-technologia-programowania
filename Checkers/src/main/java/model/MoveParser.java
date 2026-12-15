package model;

public class MoveParser {
    public static Move parse(String s) {
        if (s == null) throw new IllegalArgumentException("Puste wejscie");
        s = s.trim().toUpperCase();
        if (!s.matches("[A-H][1-8]-[A-H][1-8]"))
            throw new IllegalArgumentException("Zly format ruchu: " + s);
        String[] parts = s.split("-");
        int[] from = coord(parts[0]);
        int[] to = coord(parts[1]);
        return new Move(from[0], from[1], to[0], to[1]);
    }

    private static int[] coord(String c) {
        int col = c.charAt(0) - 'A';
        int row = 8 - (c.charAt(1) - '0');
        return new int[]{row, col};
    }

    public static String format(int row, int col) {
        char c = (char) ('A' + col);
        int r = 8 - row;
        return String.valueOf(c) + r;
    }
}
