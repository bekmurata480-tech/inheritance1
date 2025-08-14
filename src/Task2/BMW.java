package Task2;

public class BMW extends AvtoSalon{

    private String model;
    private String color;
    private int year;
    private double price;


    public BMW(String model, double price, int year, String color, String name, String address, String country, int numberCar) {

        super(name, address, country, numberCar);
        this.model = model;
        this.color = color;
        this.year = year;
        this.price = price;
    }

    public void printInfo() {
        System.out.println("BMW: " + model + "," + price + "$, " + color + year);


    }
}
