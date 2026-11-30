import java.util.Scanner;
import java.util.ArrayList;

/* This class contains the terminal menu the organizer uses. It reads input, validates, 
* and then calls Game to do any actual work. */
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Game game = null;
    private static final String SAVE_FILE = "game-data.txt";

    public static void main(String[] args) {
        game = GameStorage.load(SAVE_FILE);
        if (game != null) {
            System.out.println("Loaded saved game: " + game.getDate() + " at " + game.getLocation());
        }
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    createGame();
                    break;
                case "2":
                    if (gameExists()) {
                        addPlayer();
                    }
                    break;
                case "3":
                    if (gameExists()) {
                        updateRsvp();
                    }
                    break;
                case "4":
                    if (gameExists()) {
                        viewRoster();
                    }
                    break;
                case "5":
                    if (gameExists()) {
                        makeTeams();
                    }
                    break;
                case "6":
                    if (game != null) {
                        if (GameStorage.save(game, SAVE_FILE)) {
                            System.out.println("Game saved.");
                        } else {
                            System.out.println("Could not save the game.");
                        }
                    }
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Not a valid option. Enter a number from 1 to 5.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Pickup Game Organizer");
        System.out.println("1. Create game");
        System.out.println("2. Add player");
        System.out.println("3. Update RSVP");
        System.out.println("4. View roster");
        System.out.println("5. Make teams");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    // Options 2-4 all need a game to work on. This checks for it so a
    // NullPointerException
    // doesn't occur.
    private static boolean gameExists() {
        if (game == null) {
            System.out.println("No game yet. Choose 1 to create a game first.");
            return false;
        }
        return true;
    }

    private static void createGame() {
        // The MVP only tracks one game, this gives a check to ask if the user
        // wants to erase the previous game.
        if (game != null) {
            if (!askYesNo("A game already exists. Replace it? (y/n): ")) {
                System.out.println("Kept the current game.");
                return;
            }
        }
        String date = readDate("Date (MM/DD): ");
        String location = readNonEmpty("Location: ");
        int limit = readIntInRange("Player limit (2-22): ", 2, 22);
        // Capped at 22 to stay realistic. Starts at 2 because doesn't make sense to
        // have a game with 1 player.
        game = new Game(date, location, limit);
        System.out.println("Game created: " + date + " at " + location + " (" + limit + " players)");
    }

    /* Validates dates and makes sure they're a real month and day in the expected format. 
    * Feb 29 is allowed because no year is asked. */
    private static String readDate(String prompt) {
        int[] daysInMonth = { 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
        while (true) {
            String input = readNonEmpty(prompt);
            String[] parts = input.split("/");
            if (parts.length == 2) {
                try {
                    int month = Integer.parseInt(parts[0]);
                    int day = Integer.parseInt(parts[1]);
                    if (month >= 1 && month <= 12 && day >= 1 && day <= daysInMonth[month - 1]) {
                        return input;
                    }
                } catch (NumberFormatException e) {
                    
                }
            }
            System.out.println("Enter a real date as MM/DD, like 12/05.");
        }
    }

    private static void addPlayer() {
        String name = readNonEmpty("Player name: ");
        if (game.findPlayer(name) != null) {
            System.out.println(name + " is already on the list.");
            return;
        }
        int skill = readIntInRange("Skill level (1-5): ", 1, 5);
        game.addPlayer(name, skill);
        System.out.println(name + " added (not confirmed yet).");
    }

    private static void updateRsvp() {
        String name = readNonEmpty("Player name: ");
        Player player = game.findPlayer(name);
        if (player == null) {
            System.out.println("No player named " + name + ".");
            return;
        }
        if (askYesNo("Confirm " + player.getName() + "? (y/n): ")) {
            if (game.confirmPlayer(player)) {
                System.out.println(player.getName() + " is confirmed.");
            } else {
                System.out.println("Game is full. " + player.getName() + " was not confirmed.");
            }
        } else {
            player.setConfirmed(false);
            System.out.println(player.getName() + " is marked as not confirmed.");
        }
    }

    private static void viewRoster() {
        System.out.println();
        System.out.println("Game: " + game.getDate() + " at " + game.getLocation());
        if (game.getPlayers().isEmpty()) {
            System.out.println("No players yet. Choose 2 to add one.");
            System.out.println("Open spots: " + game.getOpenSpots());
            return;
        }
        System.out.println("Confirmed (" + game.getConfirmedCount() + "/" + game.getPlayerLimit() + "):");
        for (Player p : game.getPlayers()) {
            if (p.isConfirmed()) {
                System.out.println("  - " + p.getName() + " (skill " + p.getSkill() + ")");
            }
        }
        System.out.println("Not confirmed:");
        for (Player p : game.getPlayers()) {
            if (!p.isConfirmed()) {
                System.out.println("  - " + p.getName() + " (skill " + p.getSkill() + ")");
            }
        }
        System.out.println("Open spots: " + game.getOpenSpots());
    }

    // Only confirmed players are split into teams
    private static void makeTeams() {
        ArrayList<Player> confirmed = game.getConfirmedPlayers();
        if (confirmed.size() < 2) {
            System.out.println("Need at least 2 confirmed players to make teams.");
            return;
        }
        Team[] teams = TeamBalancer.makeTwoTeams(confirmed);
        for (Team team : teams) {
            System.out.println();
            System.out.println(team.getName() + " (total skill " + team.getTotalSkill() + "):");
            for (Player p : team.getPlayers()) {
                System.out.println("  - " + p.getName() + " (skill " + p.getSkill() + ")");
            }
        }
    }

    // Keeps asking until the user types something. trim() removes spaces so
    // names with spaces at the end or start are considered the same.
    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            // This is the regex for split so it would mess it up if the user inputs this. 
            if (input.contains("|")) {
                System.out.println("The | character isn't allowed. Try again.");
            } else if (!input.isEmpty()) {
                return input;
            } else {
                System.out.println("This can't be empty. Try again.");
            }
            System.out.println("This can't be empty. Try again.");
        }
    }

    // One helper for every number the program asks
    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            String input = readNonEmpty(prompt);
            try {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println("Enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    // Only accepts y or n, so a typo doesn't accidentally change a player's RSVP.
    private static boolean askYesNo(String prompt) {
        while (true) {
            String answer = readNonEmpty(prompt);
            if (answer.equalsIgnoreCase("y")) {
                return true;
            }
            if (answer.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }
}