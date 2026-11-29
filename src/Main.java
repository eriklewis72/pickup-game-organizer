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
}
