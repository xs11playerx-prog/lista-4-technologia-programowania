package server;

import model.Color;
import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private final GameSession session;
    private PrintWriter out;
    private Color color;

    public ClientHandler(Socket socket, GameSession session) {
        this.socket = socket;
        this.session = session;
    }

    public void setColor(Color c) { this.color = c; }
    public Color getColor() { return color; }

    public void send(String msg) {
        if (out != null) { out.print(msg); out.flush(); }
    }

    @Override
    public void run() {
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
             PrintWriter writer = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream()), true)) {

            this.out = writer;
            if (!session.join(this)) {
                send("Gra jest pelna.\n");
                return;
            }
            send("Polaczono. Grasz jako " + color + ".\n");
            session.broadcastState("Nowy gracz dolaczyl.");

            String line;
            while ((line = in.readLine()) != null) {
                if (line.isBlank()) continue;
                session.handleMove(this, line);
            }
        } catch (IOException e) {
            // клиент отключился
        } finally {
            session.playerLeft(this);
            try { socket.close(); } catch (IOException ignored) {}
        }
    }
}
