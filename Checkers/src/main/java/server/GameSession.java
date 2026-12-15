package server;

import model.*;

public class GameSession {
    private final GameState state = new GameState();
    private ClientHandler white;
    private ClientHandler black;

    public synchronized boolean join(ClientHandler h) {
        if (white == null) { white = h; h.setColor(Color.WHITE); return true; }
        if (black == null) { black = h; h.setColor(Color.BLACK); return true; }
        return false;
    }

    public synchronized void broadcastState(String message) {
        String stateStr = state.getBoard().render()
                + "Tura: " + state.getCurrentPlayer()
                + (message == null ? "" : "\n" + message) + "\n> ";
        if (white != null) white.send(stateStr);
        if (black != null) black.send(stateStr);
    }

    public synchronized void handleMove(ClientHandler sender, String rawMove) {
        if (sender.getColor() == null) {
            sender.send("Nie jestes w grze.\n> ");
            return;
        }
        if (sender.getColor() != state.getCurrentPlayer()) {
            sender.send("Nie twoja tura.\n> ");
            return;
        }
        try {
            Move m = MoveParser.parse(rawMove);
            if (state.applyMove(m)) {
                broadcastState("Ruch: " + rawMove);
            } else {
                sender.send("Nielegalny ruch.\n> ");
            }
        } catch (IllegalArgumentException e) {
            sender.send("Blad: " + e.getMessage() + "\n> ");
        }
    }

    public synchronized void playerLeft(ClientHandler h) {
        if (white == h) white = null;
        if (black == h) black = null;
        ClientHandler other = (white != null) ? white : black;
        if (other != null) other.send("Przeciwnik wyszedl.\n> ");
    }
}
