package Task2;

public class Lambargini extends AvtoSalon {
    private String model;
    private double price;
    private int year;
    private String color;


    public Lambargini(String name, String address, String country, int numberCar, String model, double price, String color, int year) {
        super(name, address, country, numberCar);
        this.model = model;
        this.price = price;
        this.color = color;
        this.year = year;
    }

    public void printInfo() {
        System.out.println("Lamborghini: " + model + "," + price + "$, " + color + year);


    }
}
