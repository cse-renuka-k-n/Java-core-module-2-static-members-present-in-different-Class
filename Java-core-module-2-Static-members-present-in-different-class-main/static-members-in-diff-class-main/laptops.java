public class laptops {
    static String brand = "HP";
    String model;
    String ram;
    double price;
    public laptops(String model, String ram, double price){
        this.model = model;
        this.ram = ram;
        this.price = price;
    }
    public static void displaybrand(){
        System.out.println("Brand: "+brand);
    }
    public void displaylaptop(){
        System.out.println("The Laptop Details are:");
        displaybrand();
        System.out.println("Model: "+model +"\n" +"RAM: "+ram +"\n" +"Price: "+price);
    }
}
