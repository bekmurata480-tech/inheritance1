package Task3;

public class Rider extends Spartan {
    int speed;
    String mountType;

    public Rider(String name, int count, int speed, String mountType) {
        super(name, count);
        this.speed = speed;
        this.mountType = mountType;
    }

    public void ride() {
        System.out.println(name + " rides at speed " + speed);
    }

    public void info() {
        System.out.println(name + " is a Rider");
    }

}
