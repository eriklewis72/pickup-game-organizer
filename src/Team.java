import java.util.ArrayList;

/* One of the two teams that were made with confirmed players. It contains 
* a total skill level for the team, so that teams can be compared. */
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
