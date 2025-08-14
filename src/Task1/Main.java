package Task1;

public class Main {
    public static void main(String[] args) {
        Sheep sheep1 = new Sheep("Lion", "Male", 15, "White");
        Tiger tiger1 = new Tiger("Sherkhan", "Male", 20, 101);


        System.out.println("Sheep name: " + sheep1.getName());
        System.out.println("Tiger number: " + tiger1.getNumber());

        sheep1.setColor("Black");
        tiger1.setAge(6);

        System.out.println("\n=== Sheep Info ===");
        sheep1.displayInfo();

        System.out.println("\n=== Tiger Info ===");
        tiger1.displayInfo();

    }
}
