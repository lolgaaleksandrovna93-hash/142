import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    private Game game;
    private Player ivan;
    private Player petr;
    private Player sergey;

    @BeforeEach
    void setUp() {
        game = new Game();
        ivan = new Player(1, "Ivan", 50);
        petr = new Player(2, "Pyotr", 70);
        sergey = new Player(3, "Sergey", 50);
    }

    // Тесты для метода register
    @Test
    void shouldRegisterNewPlayer() {
        game.register(ivan);
        assertEquals(List.of(ivan), game.getAllPlayers());
    }

    @Test
    void shouldIgnoreDuplicateRegistration() {
        game.register(ivan);
        game.register(ivan); // тот же объект
        Player anotherIvan = new Player(99, "Ivan", 10); // другой объект, но то же имя
        game.register(anotherIvan);

        assertEquals(1, game.getAllPlayers().size());
        assertTrue(game.getAllPlayers().contains(ivan));
    }

    @Test
    void shouldIgnoreNullInRegister() {
        game.register(null);
        assertTrue(game.getAllPlayers().isEmpty());
    }

    // Тесты для метода round
    @Test
    void firstPlayerWins() {
        game.register(ivan);
        game.register(petr);
        assertEquals(2, game.round("Ivan", "Pyotr")); // Pyotr сильнее (70 > 50)
    }

    @Test
    void secondPlayerWins() {
        game.register(ivan);
        game.register(petr);
        assertEquals(1, game.round("Pyotr", "Ivan"));
    }

    @Test
    void drawGame() {
        game.register(ivan);
        game.register(sergey);
        assertEquals(0, game.round("Ivan", "Sergey")); // Сила одинаковая (50 == 50)
    }

    @Test
    void shouldThrowIfFirstNotRegistered() {
        game.register(petr);
        Exception exception = assertThrows(NotRegisteredException.class, () -> game.round("Ghost", "Pyotr"));
        assertEquals("One or both players are not registered", exception.getMessage());
    }

    @Test
    void shouldThrowIfSecondNotRegistered() {
        game.register(ivan);
        Exception exception = assertThrows(NotRegisteredException.class, () -> game.round("Ivan", "Ghost"));
        assertEquals("One or both players are not registered", exception.getMessage());
    }

    @Test
    void shouldThrowIfBothNotRegistered() {
        Exception exception = assertThrows(NotRegisteredException.class, () -> game.round("A", "B"));
        assertEquals("One or both players are not registered", exception.getMessage());
    }

    @Test
    void shouldThrowIfNamesAreNull() {
        game.register(ivan);
        assertThrows(NullPointerException.class, () -> game.round(null, "Ivan"));
        assertThrows(NullPointerException.class, () -> game.round("Ivan", null));
    }
}