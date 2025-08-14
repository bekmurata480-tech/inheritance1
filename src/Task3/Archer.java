package Task3;

public class Archer extends Spartan {
    int arrows;
    String weaponType;

    public Archer(String name, int count, int arrows, String weaponType) {
        super(name, count);
        this.arrows = arrows;
        this.weaponType = weaponType;
    }

    public void shoot() {
        System.out.println(name + " shoots " + arrows + " arrows with " + weaponType);
    }

    public void info() {
        System.out.println(name + " is an Archer");
    }

}
