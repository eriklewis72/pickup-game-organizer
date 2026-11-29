import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Game game = null;
    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    createGame();
                    break;
                case "2":
                    addPlayer();
                    break;
                case "3":
                    updateRsvp();
                    break;
                case "4":
                    viewRoster();
                    break;
                case "5":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Not a valid option. Enter a number from 1 to 5.");
            }
        }           
    }

    private static void printMenu() {
        System.out.println("\nPickup Game Organizer");
        System.out.println("1. Create game");
        System.out.println("2. Add player");
        System.out.println("3. Update RSVP");
        System.out.println("4. View roster");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private static void createGame() {
        System.out.print("Date (e.g. 12/05): ");
        String date = scanner.nextLine();
        System.out.print("Location: ");
        String location = scanner.nextLine();
        System.out.print("Player limit: ");
        int limit = Integer.parseInt(scanner.nextLine());
        game = new Game(date, location, limit);
        System.out.println("Game created: " + date + " at " 
            + location + " (" + limit + " players)");
    }

    private static void addPlayer() {
        System.out.print("Player name: ");
        String name = scanner.nextLine();

        if (game.addPlayer(name)) {
            System.out.println(name + " added (not confirmed yet).");
        } else {
            System.out.println(name + " is already on the list.");
        }
    }

    private static void updateRsvp() {
        System.out.print("Player name: ");
        String name = scanner.nextLine();
        Player player = game.findPlayer(name);
        if (player == null) {
            System.out.println("No player named " + name + ".");
            return;
        }
        System.out.print("Connfirm " + player.getName() + "? (y/n): ");
        String answer = scanner.nextLine();
        if (answer.equalsIgnoreCase("y")) {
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
        System.out.println("\nGame: " + game.getDate() + " at " + game.getLocation());
        System.out.println("Confirmed (" + game.getConfirmedCount() + "/" + game.getPlayerLimit() + "):");
        for (Player p : game.getPlayers()) {
            if (p.isConfirmed()) {
                System.out.println("  - " + p.getName());
            }
        }
        System.out.println("Not confirmed:");
        for (Player p : game.getPlayers()) {
            if (!p.isConfirmed()) {
                System.out.println("  - " + p.getName());
            }
        }
        System.out.println("Open spots: " + game.getOpenSpots());

    }


}
