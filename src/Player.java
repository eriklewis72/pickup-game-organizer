/* This class represents one player on the game's list. It includes their
* name, skill level and whether they've confirmed they're coming. */

public class Player {
    private final String name;
    private boolean confirmed;
    private final int skill;

    public Player(String name, int skill) {
        this.name = name;
        this.confirmed = false;
        this.skill = skill;
    }

    public String getName() {
        return name;
    }

    public int getSkill() {
        return skill;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public void setConfirmed(boolean confirmed) {
        this.confirmed = confirmed;
    }

    @Override
    public String toString() {
        if (confirmed) {
            return name + " (skill " + skill + ", confirmed)";
        } else {
            return name + " (skill " + skill + ", not confirmed)";
        }
    }
}
