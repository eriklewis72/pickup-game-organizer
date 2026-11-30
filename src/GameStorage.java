import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/* Saves the game to a text file and loads it back, so that the roster and other info 
* isn't lost when the program closes. */
public class GameStorage {

    // The file format is: line 1: data|location|limit.
    // other lines: name|confirmed|skill
    // Decided to use "|" instead of "," because names can have commas.
    public static boolean save(Game game, String filePath) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            pw.println(game.getDate() + "|" + game.getLocation() + "|" + game.getPlayerLimit());
            for (Player p : game.getPlayers()) {
                pw.println(p.getName() + "|" + p.isConfirmed() + "|" + p.getSkill());
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public static Game load(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String header = br.readLine();
            if (header == null) {
                return null;
            }
            String[] gameParts = header.split("\\|"); // split() uses regex, | means "or" so it has to be escaped
            if (gameParts.length != 3) {
                System.out.println("Save file is damaged. Starting with no game.");
                return null;
            }
            Game game = new Game(gameParts[0], gameParts[1], Integer.parseInt(gameParts[2]));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length != 3) {
                    continue;
                }
                int skill = Integer.parseInt(parts[2]);
                game.addPlayer(parts[0], skill);
                game.findPlayer(parts[0]).setConfirmed(Boolean.parseBoolean(parts[1]));
            }
            return game;
        } catch (FileNotFoundException e) {
            return null;
        } catch (IOException | NumberFormatException e) {
            System.out.println("Save file is damaged. Starting with no game.");
            return null;
        }
    }
}
