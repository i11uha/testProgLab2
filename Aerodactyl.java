import ru.ifmo.se.pokemon.*;

public final class Aerodactyl extends Pokemon {
    public Aerodactyl(String name, int level) {
        super(name, level);
        setType(Type.ROCK, Type.FLYING);
        setStats(80, 105, 65, 60, 75, 130);
        setMove(new IceFang(), new Swagger(), new Confide(), new FireFang());
    }
}
