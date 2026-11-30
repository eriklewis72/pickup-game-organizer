import java.util.ArrayList;

/* This class splits confirmed players into two teams with similar total 
* skill using a snake draft */
public class TeamBalancer {
    /*
     * A snake draft is where players are sorted best to worst, then
     * picked in order. (A, B, B, A, A, ...). Whoever picks second in
     * one round picks first in the next which makes the teams pretty
     * balanced
     */
    public static Team[] makeTwoTeams(ArrayList<Player> players) {
        // Skill only goes from 1 to 5, so I checked each level
        // from 5 down because its simpler than a full sorting algorithm.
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
            // On even rounds A picks first.
            // On odd rounds B picsk first.
            if (firstPickOfRound == evenRound) {
                teamA.addPlayer(sorted.get(i));
            } else {
                teamB.addPlayer(sorted.get(i));
            }
        }
        return new Team[] { teamA, teamB };
    }
}
