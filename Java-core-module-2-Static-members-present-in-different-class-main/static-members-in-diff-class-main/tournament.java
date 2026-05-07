public class tournament {
    String tname;
    String ppool;
    String game;
    static String to = "Krafton";
    public tournament(String tname, String ppool, String game){
        this.tname = tname;
        this.ppool = ppool;
        this.game = game;
    }
    public static void displayorganizer(){
        System.out.println("Organizer: "+to);
    }
    public void displaytournament(){
        System.out.println("The Tournament Details are:");
        System.out.println("Tournament Name: "+tname +"\n" +"Prize Pool: "+ppool +"\n" +"Game: "+game);
        displayorganizer();
    }
}
