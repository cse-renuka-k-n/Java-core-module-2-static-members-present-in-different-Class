public class games {
    static String publisher = "Krafton";
    String gname;
    String category;
    public games(String gname, String category){
        this.gname = gname;
        this.category = category;
    }
    public static void displaypublisher(){
        System.out.println("Publisher: "+publisher);
    }
    public void displaygame(){
        System.out.println("The Game Details are:");
        displaypublisher();
        System.out.println("Game Name: "+gname +"\n" +"Category: "+category);
    }
}
