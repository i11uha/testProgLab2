import ru.ifmo.se.pokemon.*;

public final class FireFang extends PhysicalMove {
    public FireFang() {
        super(Type.FIRE, 65, 95);
    }

    @Override
    protected String describe() {
        return "использует Fire Fang, есть шанс поджечь или напугать!";
    }

    @Override
    protected void applyOppEffects(Pokemon pokemon) {
        if (Math.random() <= 0.1) { // 10% chance
            if (Math.random() < 0.5) { // 50% chance to burn
                Effect.burn(pokemon);
            } else { // 50% chance to flinch
                Effect.flinch(pokemon);
            }
        }
    }
}
