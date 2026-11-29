public class Player {
    private final String name;
    private boolean confirmed;
    
    public Player(String name) {
        this.name = name;
        this.confirmed = false;
    }

    public String getName() {
        return name;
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
            return name + " (confirmed)";
        } else {
            return name + " (not confirmed)";
        }
    }
    
}
