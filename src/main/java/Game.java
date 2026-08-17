import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Game {
    // Храним в списке. Для поиска по имени будем использовать Stream API или цикл.
    private final List<Player> players = new ArrayList<>();

    /**
     * Регистрация игрока. Дубликаты по имени игнорируются.
     */
    public void register(Player player) {
        if (player == null || isAlreadyRegistered(player.getName())) {
            return;
        }
        players.add(player);
    }

    private boolean isAlreadyRegistered(String name) {
        for (Player p : players) {
            if (p.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Проведение раунда между двумя игроками по именам.
     *
     * @return 0 - ничья, 1 - победил первый, 2 - победил второй
     * @throws NotRegisteredException если хотя бы один игрок не найден
     */
    public int round(String playerName1, String playerName2) {
        Objects.requireNonNull(playerName1);
        Objects.requireNonNull(playerName2);

        Player p1 = findByName(playerName1);
        Player p2 = findByName(playerName2);

        if (p1 == null || p2 == null) {
            throw new NotRegisteredException("One or both players are not registered");
        }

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

    private Player findByName(String name) {
        for (Player p : players) {
            if (p.getName().equals(name)) {
                return p;
            }
        }
        return null;
    }

    /**
     * Возвращает неизменяемую копию списка для тестов.
     */
    public List<Player> getAllPlayers() {
        return Collections.unmodifiableList(new ArrayList<>(players));
    }
}