import java.util.ArrayList;

/* This class represnts a single pickup soccer game and its roster. 
* It holds the rules, like player limit only counting confirmed players. */
public class Game {
    private final String date;
    private final String location;
    private final int playerLimit;
    private final ArrayList<Player> players;

    public Game(String date, String location, int playerLimit) {
        this.date = date;
        this.location = location;
        this.playerLimit = playerLimit;
        this.players = new ArrayList<>();
    }

    public boolean addPlayer(String name, int skill) {
        if (findPlayer(name) != null) {
            return false;
        }
        players.add(new Player(name, skill));
        return true;
    }

    // Case insensitive
    public Player findPlayer(String name) {
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    // The limit only counts confirmed players.
    public boolean confirmPlayer(Player player) {
        if (isFull()) {
            return false;
        }
        player.setConfirmed(true);
        return true;
    }

    public ArrayList<Player> getConfirmedPlayers() {
        ArrayList<Player> confirmed = new ArrayList<>();
        for (Player p : players) {
            if (p.isConfirmed()) {
                confirmed.add(p);
            }
        }
        return confirmed;
    }

    public int getConfirmedCount() {
        return getConfirmedPlayers().size();
    }

    public int getOpenSpots() {
        return playerLimit - getConfirmedCount();
    }

    public boolean isFull() {
        return getOpenSpots() == 0;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public String getDate() {
        return date;
    }

    public String getLocation() {
        return location;
    }

    public int getPlayerLimit() {
        return playerLimit;
    }
}
