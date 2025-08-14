package Task2;

public class Main {
    public static void main(String[] args) {

        BMW bmw1 = new BMW("Premium Auto", 50000,2023, "black", "M5","Bishkek, Chui 120" , "Kyrgyzistan", 6);
        BMW bmw = new BMW("German Motors", 35000, 2020, "white", "M3", "Osh, Lenin 45", "Kyrgyzistan", 5);

        Lambargini lambargini = new Lambargini("Luxury Cars", "Bishkek, Sovetskaya 50", "Kyrgyzstan", 5, "Huracan", 250000, "Red", 2023);
        Lambargini lambargini1 = new Lambargini("Exotic Auto", "Osh, Kurmanjan Datka 30", "Kyrgyzstan", 3, "Aventador", 350000, "Yellow", 2022);

        bmw1.printInfo();
        System.out.println();
        bmw.printInfo();
        System.out.println();

        lambargini.printInfo();
        System.out.println();
        lambargini1.printInfo();
        System.out.println();



    }
}
