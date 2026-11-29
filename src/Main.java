public class Main {
    public static void main(String[] args) {
        Game game = new Game("12/05", "Memorial Park", 2);
        game.addPlayer("Alex");
        game.addPlayer("Sam");
        game.addPlayer("Jordan");
        System.out.println("Add Alex again: " + game.addPlayer("alex"));
        System.out.println("Confirm Alex: " + game.confirmPlayer(game.findPlayer("Alex")));
        System.out.println("Confirm Sam: " + game.confirmPlayer(game.findPlayer("Sam")));
        System.out.println("Confirm Jordan: " + game.confirmPlayer(game.findPlayer("Jordan")));
        System.out.println("Players: " + game.getPlayers());
        System.out.println("Open spots: " + game.getOpenSpots());
    }
}