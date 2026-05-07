public class juice {
    static String brand = "Campa";
    String flavor;
    double price;
    public juice(String flavor, double price){
        this.flavor = flavor;
        this.price = price;
    }
    public static void displaybrand(){
        System.out.println("Brand: "+brand);
    }
    public void displayjuice(){
        System.out.println("The Juice Details are:");
        displaybrand();
        System.out.println("Flavor: "+flavor +"\n" +"Price: "+price);
    }
}
