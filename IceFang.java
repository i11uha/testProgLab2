import ru.ifmo.se.pokemon.*;

public final class IceFang extends PhysicalMove {
    public IceFang() {
        super(Type.ICE, 65, 95);
    }

    @Override
    protected String describe() {
        return "использует Ice Fang, есть шанс заморозить или напугать!";
    }

    @Override
    protected void applyOppEffects(Pokemon pokemon) {
        if (Math.random() <= 0.1) { // 10% chance
            if (Math.random() < 0.5) { // 50% chance to freeze
                Effect.freeze(pokemon);
            } else { // 50% chance to flinch
                Effect.flinch(pokemon);
            }
        }
    }
}
