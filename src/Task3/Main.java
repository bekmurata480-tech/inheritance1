package Task3;

public class Main {
    public static void main(String[] args) {

        Archer archer = new Archer("Leonidas", 50, 100, "Bow");
        Knight knight = new Knight("Ajax", 30, "Thunder", 80);
        Rider rider = new Rider("Hector", 40, 60, "Horse");
        Philosopher philosopher = new Philosopher("Socrates", 20, "Athens", 95);


        archer.display();
        knight.display();
        rider.display();
        philosopher.display();
        System.out.println("\nСортировка по COUNT:");

        Spartan[] spartans = {archer, knight, rider, philosopher};
        java.util.Arrays.sort(spartans, (spartan1, spartan2) -> Integer.compare(spartan1.count, spartan2.count));
        for (Spartan s : spartans) {
            s.display();
 }
}

}

