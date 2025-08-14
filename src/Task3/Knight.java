package Task3;

public class Knight extends Spartan {
    String horseName;
    int armorLevel;

    public Knight(String name, int count, String horseName, int armorLevel) {
        super(name, count);
        this.horseName = horseName;
        this.armorLevel = armorLevel;
    }

    public void charge() {
        System.out.println(name + " charges on horse " + horseName);
    }

    public void info() {
        System.out.println(name + " is a Knight");
    }

}
