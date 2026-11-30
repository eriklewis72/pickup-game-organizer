import java.util.ArrayList;

public class Team {
    private final String name;
    private final ArrayList<Player> players = new ArrayList<>();

    public Team(String name) {
        this.name = name;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public String getName() {
        return name;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public int getTotalSkill() {
        int total = 0;
        for (Player p : players) {
            total += p.getSkill();
        }
        return total;
    }
}
