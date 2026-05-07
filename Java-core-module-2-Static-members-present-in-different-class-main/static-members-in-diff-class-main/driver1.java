public class driver1 {
    public static void main(String[] args) {
        laptops l1 = new laptops("Victus", "16GB", 75000);
        l1.displaylaptop();
        System.out.println("\n");
        tournament t1 = new tournament("BGIS", "2 Crores", "BGMI");
        t1.displaytournament();
        System.out.println("\n");
        juice j1 = new juice("Mango", 50);
        j1.displayjuice();
        System.out.println("\n");
        games g1 = new games("BGMI", "Battle Royle");
        g1.displaygame();
    }
}
    