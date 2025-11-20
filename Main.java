import ru.ifmo.se.pokemon.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        // team 1
        Pokemon p1 = new Aerodactyl("Aerodactyl", 80);
        Pokemon p2 = new Corphish("Corphish", 70);
        Pokemon p3 = new Crawdaunt("Crawdaunt", 60);

        b.addAlly(p1);
        b.addAlly(p2);
        b.addAlly(p3);

        // team 2
        Pokemon p4 = new Cleffa("Cleffa", 50);
        Pokemon p5 = new Clefairy("Clefairy", 90);
        Pokemon p6 = new Clefable("Clefable", 70);

        b.addFoe(p4);
        b.addFoe(p5);
        b.addFoe(p6);

        b.go();
    }
}
