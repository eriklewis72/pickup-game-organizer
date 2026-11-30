import java.util.ArrayList;

public class TeamBalancer {
    public static Team[] makeTwoTeams(ArrayList<Player> players) {
        ArrayList<Player> sorted = new ArrayList<>();
        for (int level = 5; level >= 1; level--) {
            for (Player p : players) {
                if (p.getSkill() == level) {
                    sorted.add(p);
                }
            }
        }
        Team teamA = new Team("Team A");
        Team teamB = new Team("Team B");
        for (int i = 0; i < sorted.size(); i++) {
            int round = i / 2;
            boolean firstPickOfRound = (i % 2 == 0);
            boolean evenRound = (round % 2 == 0);
            if (firstPickOfRound == evenRound) {
                teamA.addPlayer(sorted.get(i));
            } else {
                teamB.addPlayer(sorted.get(i));
            }
        }
        return new Team[]{teamA, teamB};
    }
}
