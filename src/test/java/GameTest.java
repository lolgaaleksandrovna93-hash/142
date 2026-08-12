import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    @Test
    void register_addsUniquePlayer() {
        Game game = new Game();
        Player p = new Player(1, "Alice", 10);
        game.register(p);
        assertEquals(1, game.getRegisteredPlayers().size());
        assertEquals("Alice", game.getRegisteredPlayers().get(0).getName());
    }

    @Test
    void register_rejectsDuplicateById() {
        Game game = new Game();
        Player p1 = new Player(1, "Alice", 10);
        Player p2 = new Player(1, "Alice_New", 20); // тот же id

        game.register(p1);
        assertEquals(1, game.getRegisteredPlayers().size());

        game.register(p2);
        // Ветка anyMatch = true отработана
        assertEquals(1, game.getRegisteredPlayers().size(), "Duplicate by ID should not be added");
        assertEquals("Alice", game.getRegisteredPlayers().get(0).getName(), "Original player should remain");
    }

    @Test
    void register_rejectsNullPlayer() {
        Game game = new Game();
        assertThrows(IllegalArgumentException.class, () -> game.register(null));
    }

    @Test
    void round_bothRegistered_firstWins() {
        Game game = new Game();
        game.register(new Player(1, "Alice", 20));
        game.register(new Player(2, "Bob", 10));
        assertEquals(1, game.round("Alice", "Bob"));
    }

    @Test
    void round_bothRegistered_secondWins() {
        Game game = new Game();
        game.register(new Player(1, "Alice", 10));
        game.register(new Player(2, "Bob", 20));
        assertEquals(2, game.round("Alice", "Bob"));
    }

    @Test
    void round_bothRegistered_draw() {
        Game game = new Game();
        game.register(new Player(1, "Alice", 15));
        game.register(new Player(2, "Bob", 15));
        assertEquals(0, game.round("Alice", "Bob"));
    }

    @Test
    void round_firstNotRegistered_throwsException() {
        Game game = new Game();
        game.register(new Player(2, "Bob", 20));
        NotRegisteredException thrown = assertThrows(
                NotRegisteredException.class,
                () -> game.round("Alice", "Bob")
        );
        assertTrue(thrown.getMessage().contains("not registered"));
    }

    @Test
    void round_secondNotRegistered_throwsException() {
        Game game = new Game();
        game.register(new Player(1, "Alice", 20));
        NotRegisteredException thrown = assertThrows(
                NotRegisteredException.class,
                () -> game.round("Alice", "Bob")
        );
        assertTrue(thrown.getMessage().contains("not registered"));
    }

    @Test
    void round_bothNotRegistered_throwsException() {
        Game game = new Game();
        NotRegisteredException thrown = assertThrows(
                NotRegisteredException.class,
                () -> game.round("Alice", "Bob")
        );
        assertTrue(thrown.getMessage().contains("not registered"));
    }

    @Test
    void round_nullNames_throwsIllegalArgument() {
        Game game = new Game();
        game.register(new Player(1, "Alice", 10));
        assertThrows(IllegalArgumentException.class, () -> game.round(null, "Alice"));
        assertThrows(IllegalArgumentException.class, () -> game.round("Alice", null));
    }

    @Test
    void player_invalidStrength_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> new Player(1, "A", -1));
    }

    @Test
    void player_invalidName_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> new Player(1, "", 10));
        assertThrows(IllegalArgumentException.class, () -> new Player(1, null, 10));
    }
}