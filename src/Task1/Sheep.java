package Task1;

public class Sheep extends Animals {
    private  String color;

    public Sheep(String name, String gender, int age, String color) {
        super(name, gender, age);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Color: " + color);
    }



}
