import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Game {
    private final List<Player> registeredPlayers = new ArrayList<>();

    /**
     * Регистрирует игрока, если он ещё не зарегистрирован.
     */
    public void register(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("player must not be null");
        }
        // Проверка на дубли по id (можно по имени, но id логичнее)
        if (registeredPlayers.stream().anyMatch(p -> p.getId() == player.getId())) {
            return; // или выбросить исключение, если требуется строгое поведение
        }
        registeredPlayers.add(player);
    }

    /**
     * Проводит раунд между двумя игроками по их именам.
     * Возвращает:
     *  0 — ничья
     *  1 — победа первого
     *  2 — победа второго
     *
     * @throws NotRegisteredException если хотя бы один из игроков не зарегистрирован
     */
    public int round(String playerName1, String playerName2) {
        if (playerName1 == null || playerName2 == null) {
            throw new IllegalArgumentException("player names must not be null");
        }

        Optional<Player> p1Opt = registeredPlayers.stream()
                .filter(p -> p.getName().equals(playerName1))
                .findFirst();

        Optional<Player> p2Opt = registeredPlayers.stream()
                .filter(p -> p.getName().equals(playerName2))
                .findFirst();

        if (p1Opt.isEmpty() || p2Opt.isEmpty()) {
            throw new NotRegisteredException("One or both players are not registered");
        }

        Player p1 = p1Opt.get();
        Player p2 = p2Opt.get();

        int s1 = p1.getStrength();
        int s2 = p2.getStrength();

        if (s1 > s2) {
            return 1;
        } else if (s2 > s1) {
            return 2;
        } else {
            return 0;
        }
    }

    // Для тестов удобно иметь геттер (не обязателен по ТЗ)
    public List<Player> getRegisteredPlayers() {
        return new ArrayList<>(registeredPlayers);
    }
}