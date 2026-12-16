# Checkers (Warcaby) — Aplikacja Klient–Serwer (Java 17 + Maven)

Konsolowa gra w warcaby zrealizowana w architekturze **klient–serwer** z wykorzystaniem gniazd sieciowych TCP (`java.net.Socket`, `ServerSocket`). Projekt realizuje podstawowe zasady gry (Iteracja 1, zasady 1–4) oraz wykorzystuje wzorzec projektowy **Adapter** (`MoveAdapter`, `MoveParserAdapter`) do konwersji notacji ruchów między warstwą sieciową a modelem gry.

## Spis treści

1. [Funkcjonalności i zakres projektu](#funkcjonalności-i-zakres-projektu)

2. [Architektura i wzorce projektowe](#architektura-i-wzorce-projektowe)

3. [Wymagania wstępne](#wymagania-wstępne)

4. [Struktura projektu](#struktura-projektu)

5. [Kompilacja i uruchamianie testów](#kompilacja-i-uruchamianie-testów)

6. [Jak uruchomić i obsługiwać aplikację](#jak-uruchomić-i-obsługiwać-aplikację)

7. [Zasady gry i sterowanie w konsoli](#zasady-gry-i-sterowanie-w-konsoli)

8. [Przykładowy przebieg rozgrywki](#przykładowy-przebieg-rozgrywki)

9. [Rozwiązywanie typowych problemów](#rozwiązywanie-typowych-problemów)

## Funkcjonalności i zakres projektu

* **Rozgrywka sieciowa dla 2 graczy:** serwer obsługuje maksymalnie dwóch połączonych klientów (`WHITE` oraz `BLACK`), synchronizując stan planszy po każdym wykonanym ruchu.

* **Walidacja ruchów po stronie serwera:** sprawdzanie kolejności tur, granic planszy ($8 \times 8$), koloru pionka, pola docelowego oraz poprawności bicia.

* **Tekstowy interfejs planszy (ASCII):** czytelna reprezentacja planszy w terminalu z oznaczeniami kolumn `A–H` i wierszy `1–8`.

* **Testy jednostkowe (JUnit 5):** zestaw testów pokrywających logikę planszy (`BoardTest`), parsowanie i adaptację ruchów (`MoveParserTest`) oraz zarządzanie sesją sieciową (`GameSessionTest`).

## Architektura i wzorce projektowe

Projekt podzielono na trzy główne pakiety (`model`, `server`, `client`) oraz pakiet testów (`test`):

* **Architektura Klient–Serwer (TCP):** `Server` nasłuchuje na porcie `5000` i dla każdego połączenia tworzy osobny wątek `ClientHandler`, który komunikuje się ze współdzieloną, synchronizowaną sesją `GameSession`.

* **Wzorzec Adapter (`MoveAdapter` / `MoveParserAdapter`):** oddziela `GameSession` od konkretnej implementacji parsera tekstowego (`MoveParser`), umożliwiając łatwą podmianę lub rozszerzenie sposobu wprowadzania ruchów (np. pod przyszłe GUI lub bota) bez modyfikacji logiki sesji.

## Wymagania wstępne

* **Java JDK 17** lub nowsza

* **Apache Maven 3.8+**

* Dostęp do terminala (Linux, macOS, Windows)

## Struktura projektu

```
Checkers-main/
├── pom.xml                        # Konfiguracja Maven i JUnit 5
├── README.md                      # Dokumentacja projektu
└── src/
    ├── main/java/
    │   ├── model/                 # Logika gry i wzorzec Adapter
    │   │   ├── Board.java         # Plansza 8x8, ruchy i widok ASCII
    │   │   ├── Color.java         # Kolory stron (WHITE, BLACK)
    │   │   ├── Field.java         # Pojedyncze pole planszy
    │   │   ├── GameState.java     # Stan gry (plansza + tura)
    │   │   ├── Move.java          # Współrzędne ruchu
    │   │   ├── MoveAdapter.java   # Interfejs Adaptera ruchu
    │   │   ├── MoveParser.java    # Parser notacji np. A3-B4
    │   │   ├── MoveParserAdapter.java # Adapter dla MoveParser
    │   │   └── Piece.java         # Pionek ('w' lub 'b')
    │   ├── server/                # Warstwa sieciowa serwera
    │   │   ├── Server.java        # Start serwera (port 5000)
    │   │   ├── GameSession.java   # Sesja rozgrywki (2 graczy)
    │   │   └── ClientHandler.java # Wątek obsługi klienta
    │   └── client/                # Aplikacja kliencka
    │       └── Client.java        # Klient konsolowy TCP
    └── test/java/test/            # Testy jednostkowe JUnit 5
        ├── BoardTest.java         # Testy planszy i tur
        └── GameSessionTest.java   # Testy sesji sieciowej



```

## Kompilacja i uruchamianie testów

Wszystkie polecenia wykonuj w katalogu głównym projektu (`Checkers-main`):

```
# Kompilacja kodu, uruchomienie testów jednostkowych i spakowanie projektu do pliku JAR
mvn clean package



```

Aby uruchomić wyłącznie testy jednostkowe:

```
mvn test



```

## Jak uruchomić i obsługiwać aplikację

Do rozegrania partii potrzebne są **trzy osobne okna terminala** (jedno dla serwera oraz po jednym dla każdego z dwóch graczy).

### 1. Uruchomienie serwera (Terminal 1)

```
java -cp target/classes server.Server



```

Poprawne uruchomienie potwierdzi komunikat:

```
Serwer uruchomiony na porcie 5000



```

### 2. Dołączenie pierwszego gracza — Białe (Terminal 2)

```
java -cp target/classes client.Client



```

*(Opcjonalnie możesz podać własny adres hosta oraz port jako argumenty wywołania: `java -cp target/classes client.Client localhost 5000`)*

Pierwszy połączony klient otrzymuje kolor **WHITE** (piony `w` na dole planszy).

### 3. Dołączenie drugiego gracza — Czarne (Terminal 3)

```
java -cp target/classes client.Client



```

Drugi połączony klient otrzymuje kolor **BLACK** (piony `b` na górze planszy). Próba dołączenia kolejnego (trzeciego) klienta zostanie odrzucona komunikatem `Gra jest pelna.`.

## Zasady gry i sterowanie w konsoli

1. **Kolejność tur:** Partię zawsze rozpoczyna gracz grający **białymi (`WHITE`)**.

2. **Format wprowadzania ruchu:** Ruch wpisuje się w formacie `POLE_STARTOWE-POLE_DOCELOWE` (wielkość liter nie ma znaczenia), np.:

   ```
   A3-B4
   
   
   
   ```

3. **Legenda planszy w konsoli:**

   * `w` — pion gracza białego (`WHITE`)

   * `b` — pion gracza czarnego (`BLACK`)

   * `_` — wolne ciemne pole (dostępne do ruchu)

   * `.` — jasne pole (wyłączone z gry)

4. **Dozwolone ruchy (Iteracja 1):**

   * **Ruch zwykły:** o $1$ pole po przekątnej **do przodu** na wolne ciemne pole.

   * **Bicie pojedyncze:** skok o $2$ pola po przekątnej (**do przodu lub do tyłu**) nad pionem przeciwnika na wolne ciemne pole bezpośrednio za nim (bez przymusu bicia).

5. **Zakończenie pracy:** Aby opuścić grę po stronie klienta, zamknij terminal lub naciśnij `Ctrl + C` (drugi gracz otrzyma komunikat `Przeciwnik wyszedl.`). Serwer zatrzymuje się również skrótem `Ctrl + C`.

## Przykładowy przebieg rozgrywki

Po dołączeniu obu graczy w konsoli wyświetlana jest aktualna plansza oraz informacja o turze:

```
   A B C D E F G H
8  . b . b . b . b  8
7  b . b . b . b .  7
6  . b . b . b . b  6
5  _ . _ . _ . _ .  5
4  . _ . _ . _ . _  4
3  w . w . w . w .  3
2  . w . w . w . w  2
1  w . w . w . w .  1
   A B C D E F G H
Tura: WHITE
Nowy gracz dolaczyl.
> A3-B4



```

Po wpisaniu poprawnego ruchu plansza jest aktualizowana u obu graczy, a tura przechodzi na `BLACK`.
