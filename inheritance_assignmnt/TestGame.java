package inheritance_assignmnt;

public class TestGame {
    public static void main(String[] args) {
        Football footballPlayer = new Football("Football", "Lionel Messi", 30);
        System.out.println("===Football Details===");
        footballPlayer.printDetails();

        System.out.println();

        Batsman batsman = new Batsman("Cricket", "Batsman", 5000);
        System.out.println("===Cricket Details===");
        batsman.printDetails();

        System.out.println();

        Baller baller = new Baller("Cricket", "Baller", 257);
        System.out.println("===Baller Details===");
        baller.printDetails();
    }
}
