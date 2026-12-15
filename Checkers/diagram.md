classDiagram
    direction LR

    namespace model {
        class Color {
            <<enumeration>>
            WHITE
            BLACK
            +opposite() Color
        }

        class Piece {
            -Color color
            +Piece(Color)
            +getColor() Color
            +toString() String
        }

        class Field {
            -int row
            -int col
            -Piece piece
            +Field(int, int)
            +getRow() int
            +getCol() int
            +getPiece() Piece
            +setPiece(Piece)
            +isEmpty() boolean
            +isDark() boolean
        }

        class Move {
            -int fromRow
            -int fromCol
            -int toRow
            -int toCol
            +Move(int, int, int, int)
            +getFromRow() int
            +getFromCol() int
            +getToRow() int
            +getToCol() int
        }

        class MoveAdapter {
            <<interface>>
            +adapt(String rawMove) Move
            +formatMove(Move move) String
        }

        class MoveParser {
            +parse(String s)$ Move
            -coord(String c)$ int[]
            +format(int row, int col)$ String
        }

        class MoveParserAdapter {
            +adapt(String rawMove) Move
            +formatMove(Move move) String
        }

        class Board {
            -Field[][] fields
            +Board()
            -setupInitial()
            +getField(int, int) Field
            +inBounds(int, int) boolean
            +tryMove(Move, Color) boolean
            +render() String
        }

        class GameState {
            -Board board
            -Color currentPlayer
            +GameState()
            +getBoard() Board
            +getCurrentPlayer() Color
            +applyMove(Move) boolean
        }
    }

    namespace server {
        class Server {
            -int PORT$
            +main(String[] args)$
        }

        class GameSession {
            -GameState state
            -MoveAdapter moveAdapter
            -ClientHandler white
            -ClientHandler black
            +join(ClientHandler) boolean
            +broadcastState(String)
            +handleMove(ClientHandler, String)
            +playerLeft(ClientHandler)
        }

        class ClientHandler {
            -Socket socket
            -GameSession session
            -PrintWriter out
            -Color color
            +ClientHandler(Socket, GameSession)
            +setColor(Color)
            +getColor() Color
            +send(String)
            +run()
        }
    }

    namespace client {
        class Client {
            +main(String[] args)$
        }
    }

    Piece --> Color
    Field --> Piece
    Board "1" *-- "64" Field
    Board ..> Move
    Board ..> Color
    GameState "1" *-- "1" Board
    GameState --> Color
    MoveParser ..> Move
    MoveParserAdapter ..|> MoveAdapter
    MoveParserAdapter ..> MoveParser
    MoveParserAdapter ..> Move

    Server ..> GameSession
    Server ..> ClientHandler
    GameSession "1" *-- "1" GameState
    GameSession --> MoveAdapter
    GameSession "0..2" o-- "0..2" ClientHandler
    ClientHandler --> GameSession
    ClientHandler --> Color
    Client ..> Server : TCP Socket