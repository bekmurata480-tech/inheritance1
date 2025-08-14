package Task3;

public class Philosopher extends Spartan{
    String school;
    int wisdomLevel;

    public Philosopher(String name, int count, String school, int wisdomLevel) {
        super(name, count);
        this.school = school;
        this.wisdomLevel = wisdomLevel;
    }

    public void think() {
        System.out.println(name + " thinks in school " + school);
    }

    public void info() {
        System.out.println(name + " is a Philosopher");
    }

}
