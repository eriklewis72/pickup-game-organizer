public class Main {
    public static void main(String[] args) {
        Player alex = new Player("Alex");
        Player sam = new Player("Sam");
        alex.setConfirmed(true);
        System.out.println(alex);
        System.out.println(sam);
    }
}
